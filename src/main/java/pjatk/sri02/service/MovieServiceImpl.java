package pjatk.sri02.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pjatk.sri02.common.persistance.Movie;
import pjatk.sri02.model.MovieDto;
import pjatk.sri02.repository.MovieJpaRepository;
import pjatk.sri02.service.api.MovieService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieJpaRepository movieJpaRepository;

    @Override
    public MovieDto getMovie(String id) {
        Movie movie = movieJpaRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Movie not found"));
        return mapMovieToDto(movie);
    }

    @Override
    public List<MovieDto> getAllMovies() {
        List<Movie> movies = movieJpaRepository.findAll();
        return movies.stream().map(this::mapMovieToDto).toList();
    }

    @Override
    public void addMovie(MovieDto movieDto) {

    }

    @Override
    public void updateMovie(MovieDto movieDto) {

    }

    @Override
    public void deleteMovie(String id) {

    }

    private MovieDto mapMovieToDto(Movie movie) {
        return new MovieDto(
                movie.getTitle(),
                movie.getPublishingDate(),
                movie.getDescription(),
                movie.getDirector(),
                movie.getRating());
    }
}
