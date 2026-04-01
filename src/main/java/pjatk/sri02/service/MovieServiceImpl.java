package pjatk.sri02.service;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.Link;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pjatk.sri02.common.exceptionhandling.ResourceNotFoundException;
import pjatk.sri02.common.persistance.Actor;
import pjatk.sri02.common.persistance.Movie;
import pjatk.sri02.common.persistance.MovieActor;
import pjatk.sri02.controller.ActorController;
import pjatk.sri02.controller.MovieController;
import pjatk.sri02.mapper.MovieMapper;
import pjatk.sri02.model.MovieDto;
import pjatk.sri02.model.MovieWithActorsDto;
import pjatk.sri02.model.MovieWithRoleDto;
import pjatk.sri02.repository.ActorJpaRepository;
import pjatk.sri02.repository.MovieActorJpaRepository;
import pjatk.sri02.repository.MovieJpaRepository;
import pjatk.sri02.service.api.MovieService;

import java.util.Collection;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;
import static pjatk.sri02.common.exceptionhandling.ErrorConstants.ACTOR_NOT_ASSIGNED_TO_MOVIE_MESSAGE;
import static pjatk.sri02.common.exceptionhandling.ErrorConstants.MOVIE_NOT_FOUND_MESSAGE;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieJpaRepository movieJpaRepository;
    private final ActorJpaRepository actorJpaRepository;
    private final MovieActorJpaRepository movieActorJpaRepository;
    private final MovieMapper movieMapper;

    @Override
    public MovieWithActorsDto getMovieWithActorsById(String movieId) {
        MovieWithActorsDto movieWithActorsDto = movieMapper.mapToMovieWithActorsDto(findMovieWithActorsById(movieId));
        movieWithActorsDto.getActors().forEach(e -> e.add(getLinkForActor(e.getId())));
        return movieWithActorsDto.add(getSelfLinkForMovie(movieId));
    }

    @Override
    public CollectionModel<MovieDto> getAllMovies() {
        List<Movie> movies = movieJpaRepository.findAll();

        List<MovieDto> movieDtoList = movies.stream()
                .map(movie -> {
                    MovieDto movieDto = movieMapper.mapToMovieDto(movie);
                    movieDto.add(getSelfLinkForMovie(movieDto.getId()));
                    movieDto.add(getLinkActorsForMovie(movieDto.getId()));
                    return movieDto;
                })
                .toList();
        return CollectionModel.of(movieDtoList, getAllMoviesLink());
    }

    @Override
    public Collection<MovieWithRoleDto> getMoviesByActorId(String actorId) {
        List<MovieActor> moviesList = movieActorJpaRepository.findAllByActorId(actorId);
        return moviesList.stream()
                .map(e -> {
                    MovieWithRoleDto movieDto = movieMapper.mapToMovieWithRoleToDto(e);
                    return movieDto.add(getSelfLinkForMovie(movieDto.getId()));
                })
                .toList();
    }

    @Override
    public String addMovie(MovieDto movieDto) {
        Movie movie = movieJpaRepository.save(movieMapper.mapToMovie(movieDto));
        return movie.getId();
    }

    @Override
    public void updateMovie(MovieDto movieDto, String movieId) {
        Movie movie = movieJpaRepository.findByIdOrThrow(movieId);
        movieDto.setId(movie.getId());
        Movie movieToUpdate = movieMapper.mapToMovie(movieDto);
        movieJpaRepository.save(movieToUpdate);
    }

    @Override
    public void deleteMovie(String movieId) {
        Movie movie = movieJpaRepository.findByIdOrThrow(movieId);
        movieJpaRepository.delete(movie);
    }

    @Override
    @Transactional
    public void addActorToMovie(String movieId, String actorId, String roleName) {
        Movie movie = movieJpaRepository.findByIdOrThrow(movieId);
        Actor actor = actorJpaRepository.findByIdOrThrow(actorId);

        MovieActor movieActor = new MovieActor(roleName, movie, actor);
        movie.getMovieActors().add(movieActor);
    }

    @Override
    public void deleteActorFromMovie(String movieId, String actorId) {
        movieJpaRepository.findByIdOrThrow(movieId);
        actorJpaRepository.findByIdOrThrow(actorId);

        long deletedCount = movieActorJpaRepository.deleteByMovieIdAndActorId(movieId, actorId);

        if (deletedCount == 0) {
            throw new ResourceNotFoundException(
                    String.format(ACTOR_NOT_ASSIGNED_TO_MOVIE_MESSAGE, actorId, movieId)
            );
        }
    }

    private Link getSelfLinkForMovie(String movieId) {
        return linkTo(methodOn(MovieController.class).getMovieWithActors(movieId)).withSelfRel();
    }

    private Link getLinkActorsForMovie(String movieId) {
        return linkTo(methodOn(MovieController.class).getActorsByMovieId(movieId)).withRel("actors");
    }

    private Link getAllMoviesLink() {
        return linkTo(methodOn(MovieController.class).getAllMovies()).withSelfRel();
    }

    private Link getLinkForActor(String actorId) {
        return linkTo(methodOn(ActorController.class).getActorWithMovies(actorId)).withSelfRel();
    }

    private Movie findMovieWithActorsById(String id) {
        return movieJpaRepository.findMovieWithActors(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format(MOVIE_NOT_FOUND_MESSAGE, id)));
    }
}
