package pjatk.sri02.service.api;

import pjatk.sri02.model.MovieDto;
import pjatk.sri02.model.MovieWithActorsDto;

import java.util.List;

public interface MovieService {

    MovieWithActorsDto getMovieById(String id);

    List<MovieDto> getAllMovies();

    String addMovie(MovieDto movieDto);

    void updateMovie(MovieDto movieDto, String movieId);

    void deleteMovie(String id);
}
