package pjatk.sri02.service;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.Link;
import org.springframework.stereotype.Service;
import pjatk.sri02.common.exceptionhandling.ResourceNotFoundException;
import pjatk.sri02.common.persistance.Movie;
import pjatk.sri02.common.persistance.MovieActor;
import pjatk.sri02.controller.ActorController;
import pjatk.sri02.controller.MovieController;
import pjatk.sri02.mapper.MovieMapper;
import pjatk.sri02.model.MovieDto;
import pjatk.sri02.model.MovieWithActorsDto;
import pjatk.sri02.model.MovieWithRoleDto;
import pjatk.sri02.repository.MovieActorJpaRepository;
import pjatk.sri02.repository.MovieJpaRepository;
import pjatk.sri02.service.api.MovieService;

import java.util.Collection;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieJpaRepository movieJpaRepository;
    private final MovieActorJpaRepository movieActorJpaRepository;
    private final MovieMapper movieMapper;

    private static final String MOVIE_NOT_FOUND_MESSAGE = "Movie of id: %s has not been found";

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
        Movie movie = findMovieById(movieId);
        movieDto.setId(movie.getId());
        Movie movieToUpdate = movieMapper.mapToMovie(movieDto);
        movieJpaRepository.save(movieToUpdate);
    }

    @Override
    public void deleteMovie(String id) {
        Movie movie = findMovieById(id);
        movieJpaRepository.delete(movie);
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

    private Movie findMovieById(String id) {
        return movieJpaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format(MOVIE_NOT_FOUND_MESSAGE, id)));
    }

    private Movie findMovieWithActorsById(String id) {
        return movieJpaRepository.findMovieWithActors(id)
                .orElseThrow(() -> new ResourceNotFoundException(String.format(MOVIE_NOT_FOUND_MESSAGE, id)));
    }
}
