package pjatk.sri02.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pjatk.sri02.common.exceptionhandling.ResourceNotFoundException;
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
        return mapMovieToDto(findMovieById(id));
    }

    @Override
    public List<MovieDto> getAllMovies() {
        List<Movie> movies = movieJpaRepository.findAll();
        return movies.stream().map(this::mapMovieToDto).toList();
    }

    @Override
    public String addMovie(MovieDto movieDto) {
        Movie movie = movieJpaRepository.save(mapDtoToMovie(movieDto));
        return movie.getId();
    }

    @Override
    public void updateMovie(MovieDto movieDto, String movieId) {
        Movie movie = findMovieById(movieId);
        movieDto.setId(movie.getId());
        Movie movieToSave = mapDtoToMovie(movieDto);
        movieJpaRepository.save(movieToSave);
    }

    @Override
    public void deleteMovie(String id) {
        Movie movie = findMovieById(id);
        movieJpaRepository.delete(movie);
    }

    private MovieDto mapMovieToDto(Movie movie) {
        return MovieDto.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .publishingDate(movie.getPublishingDate())
                .description(movie.getDescription())
                .director(movie.getDirector())
                .rating(movie.getRating())
                .build();
    }

    private Movie mapDtoToMovie(MovieDto movieDto) {
        return Movie.builder()
                .title(movieDto.getTitle())
                .publishingDate(movieDto.getPublishingDate())
                .description(movieDto.getDescription())
                .director(movieDto.getDirector())
                .rating(movieDto.getRating())
                .build();
    }

    private Movie findMovieById(String id) {
        return movieJpaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie of id: " + id + " has not been found"));
    }
}
