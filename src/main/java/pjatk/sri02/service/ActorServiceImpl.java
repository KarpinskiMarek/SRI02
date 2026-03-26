package pjatk.sri02.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pjatk.sri02.common.exceptionhandling.ResourceNotFoundException;
import pjatk.sri02.common.persistance.Actor;
import pjatk.sri02.mapper.ActorMapper;
import pjatk.sri02.model.ActorDto;
import pjatk.sri02.model.ActorWithMoviesDto;
import pjatk.sri02.repository.ActorJpaRepository;
import pjatk.sri02.service.api.ActorService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActorServiceImpl implements ActorService {

    private final ActorJpaRepository actorJpaRepository;
    private final ActorMapper actorMapper;

    private static final String ACTOR_NOT_FOUND_MESSAGE = "Actor of id: %s has not been found";

    @Override
    public ActorWithMoviesDto getActorWithMoviesById(String actorId) {
        return actorMapper.mapActorToActorWithMoviesDto(findActorWithMoviesById(actorId));
    }

    @Override
    public List<ActorDto> getAllActors() {
        List<Actor> actors = actorJpaRepository.findAll();
        return actors.stream()
                .map(actorMapper::mapActorToDto)
                .toList();
    }

    @Override
    public String addActor(ActorDto actorDto) {
        Actor actor = actorJpaRepository.save(actorMapper.mapDtoToActor(actorDto));
        return actor.getId();
    }

    @Override
    public void updateActor(ActorDto actorDto, String actorId) {
        Actor actor = findActorById(actorId);
        actorDto.setId(actor.getId());
        Actor actorToUpdate = actorMapper.mapDtoToActor(actorDto);
        actorJpaRepository.save(actorToUpdate);
    }

    @Override
    public void deleteActor(String actorId) {
        Actor actor = findActorById(actorId);
        actorJpaRepository.delete(actor);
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
