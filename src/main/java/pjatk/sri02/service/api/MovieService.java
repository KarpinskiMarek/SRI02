package pjatk.sri02.service.api;

import org.springframework.hateoas.CollectionModel;
import pjatk.sri02.model.MovieDto;
import pjatk.sri02.model.MovieWithRoleDto;
import pjatk.sri02.model.MovieWithActorsDto;

import java.util.Collection;

public interface MovieService {

    MovieWithActorsDto getMovieWithActorsById(String id);

    CollectionModel<MovieDto> getAllMovies();

    Collection<MovieWithRoleDto> getMoviesByActorId(String actorId);

    String addMovie(MovieDto movieDto);

    void updateMovie(MovieDto movieDto, String movieId);

    void deleteMovie(String id);

    void addActorToMovie(String movieId, String actorId, String roleName);

    void deleteActorFromMovie(String movieId, String actorId);
}
