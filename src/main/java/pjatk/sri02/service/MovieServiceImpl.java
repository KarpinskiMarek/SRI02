package pjatk.sri02.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pjatk.sri02.common.exceptionhandling.ResourceNotFoundException;
import pjatk.sri02.common.persistance.Movie;
import pjatk.sri02.mapper.ActorMapper;
import pjatk.sri02.mapper.MovieMapper;
import pjatk.sri02.model.ActorDto;
import pjatk.sri02.model.MovieDto;
import pjatk.sri02.model.MovieWithActorsDto;
import pjatk.sri02.repository.MovieJpaRepository;
import pjatk.sri02.service.api.MovieService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieJpaRepository movieJpaRepository;
    private final MovieMapper movieMapper;
    private final ActorMapper actorMapper;

    @Override
    public MovieWithActorsDto getMovieById(String id) {
        return movieMapper.mapMovieToDtoWithActors(findMovieWithActors(id));
    }

    @Override
    public List<MovieDto> getAllMovies() {
        List<Movie> movies = movieJpaRepository.findAll();
        return movies.stream().map(movieMapper::mapMovieToDto).toList();
    }

    @Override
    public String addMovie(MovieDto movieDto) {
        Movie movie = movieJpaRepository.save(movieMapper.mapDtoToMovie(movieDto));
        return movie.getId();
    }

    @Override
    public void updateMovie(MovieDto movieDto, String movieId) {
        Movie movie = findMovieById(movieId);
        movieDto.setId(movie.getId());
        Movie movieToSave = movieMapper.mapDtoToMovie(movieDto);
        movieJpaRepository.save(movieToSave);
    }

    @Override
    public void deleteMovie(String id) {
        Movie movie = findMovieById(id);
        movieJpaRepository.delete(movie);
    }

    private Movie findMovieById(String id) {
        return movieJpaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie of id: " + id + " has not been found"));
    }

    private Movie findMovieWithActors(String id) {
        return movieJpaRepository.findMovieWithActors(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie of id: " + id + " has not been found"));
    }


}
