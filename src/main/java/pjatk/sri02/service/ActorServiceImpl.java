package pjatk.sri02.service;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.Link;
import org.springframework.stereotype.Service;
import pjatk.sri02.common.exceptionhandling.ResourceNotFoundException;
import pjatk.sri02.common.persistance.Actor;
import pjatk.sri02.common.persistance.MovieActor;
import pjatk.sri02.controller.ActorController;
import pjatk.sri02.controller.MovieController;
import pjatk.sri02.mapper.ActorMapper;
import pjatk.sri02.model.ActorDto;
import pjatk.sri02.model.ActorWithMoviesDto;
import pjatk.sri02.model.ActorWithRoleDto;
import pjatk.sri02.repository.ActorJpaRepository;
import pjatk.sri02.repository.MovieActorJpaRepository;
import pjatk.sri02.service.api.ActorService;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
@RequiredArgsConstructor
public class ActorServiceImpl implements ActorService {

    private final ActorJpaRepository actorJpaRepository;
    private final ActorMapper actorMapper;
    private final MovieActorJpaRepository movieActorJpaRepository;

    private static final String ACTOR_NOT_FOUND_MESSAGE = "Actor of id: %s has not been found";

    @Override
    public ActorWithMoviesDto getActorWithMoviesById(String actorId) {
        ActorWithMoviesDto actorWithMoviesDto = actorMapper.mapToActorWithMoviesDto(findActorWithMoviesById(actorId));
        actorWithMoviesDto.getMovies().forEach(e -> e.add(getLinkForMovies(e.getId())));
        return actorWithMoviesDto.add(getSelfLinkForActor(actorId));
    }

    @Override
    public CollectionModel<ActorDto> getAllActors() {
        List<Actor> actors = actorJpaRepository.findAll();

        List<ActorDto> actorWithRoleDtoList = actors.stream()
                .map(actor -> {
                    ActorDto actorDto = actorMapper.mapActorToDto(actor);
                    actorDto.add(getSelfLinkForActor(actor.getId()));
                    actorDto.add(getLinkMoviesForActor(actorDto.getId()));
                    return actorDto;
                }).toList();
        return CollectionModel.of(actorWithRoleDtoList, getAllActorsLink());
    }

    @Override
    public List<ActorWithRoleDto> getActorsByMovieId(String movieId) {
        List<MovieActor> actorsList = movieActorJpaRepository.findAllByMovieId(movieId);

        return actorsList.stream()
                .map(e -> {
                    ActorWithRoleDto actor = actorMapper.mapActorWithRoleToDto(e);
                    return actor.add(getSelfLinkForActor(actor.getId()));
                })
                .toList();
    }

    @Override
    public String addActor(ActorWithRoleDto actorWithRoleDto) {
        Actor actor = actorJpaRepository.save(actorMapper.mapDtoToActor(actorWithRoleDto));
        return actor.getId();
    }

    @Override
    public void updateActor(ActorWithRoleDto actorWithRoleDto, String actorId) {
        Actor actor = findActorById(actorId);
        actorWithRoleDto.setId(actor.getId());
        Actor actorToUpdate = actorMapper.mapDtoToActor(actorWithRoleDto);
        actorJpaRepository.save(actorToUpdate);
    }

    @Override
    public void deleteActor(String actorId) {
        Actor actor = findActorById(actorId);
        actorJpaRepository.delete(actor);
    }

    private Link getSelfLinkForActor(String actorId) {
        return linkTo(methodOn(ActorController.class).getActorWithMovies(actorId)).withSelfRel();
    }

    private Link getLinkMoviesForActor(String actorId) {
        return linkTo(methodOn(ActorController.class).getMoviesByActorId(actorId)).withRel("movies");
    }

    private Link getAllActorsLink() {
        return linkTo(methodOn(ActorController.class).getAllActors()).withSelfRel();
    }

    private Link getLinkForMovies(String movieId) {
        return linkTo(methodOn(MovieController.class).getMovieWithActors(movieId)).withSelfRel();
    }

    private Actor findActorById(String id) {
        return actorJpaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format(ACTOR_NOT_FOUND_MESSAGE, id)));
    }

    private Actor findActorWithMoviesById(String id) {
        return actorJpaRepository.findActorWithMoviesById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format(ACTOR_NOT_FOUND_MESSAGE, id)));
    }
}
