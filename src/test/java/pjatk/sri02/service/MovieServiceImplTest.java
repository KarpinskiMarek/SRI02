//package pjatk.sri02.service;
//
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import pjatk.sri02.common.exceptionhandling.ResourceNotFoundException;
//import pjatk.sri02.common.persistance.Movie;
//import pjatk.sri02.model.MovieDto;
//import pjatk.sri02.model.MovieWithActorsDto;
//import pjatk.sri02.repository.MovieJpaRepository;
//
//import java.util.List;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.when;
//
//@ExtendWith({MockitoExtension.class})
//class MovieServiceImplTest {
//
//    @Mock
//    private MovieJpaRepository movieJpaRepository;
//
//    @InjectMocks
//    private MovieServiceImpl movieServiceImpl;
//
//    @Test
//    public void shouldReturnMovieDtoWhenExists() {
//        //given
//        String id = "1";
//        Movie movie = new Movie();
//        movie.setId(id);
//        when(movieJpaRepository.findById("1")).thenReturn(Optional.of(movie));
//
//        //when
//        MovieWithActorsDto dto = movieServiceImpl.getMovieWithActorsById(id);
//
//        //then
//        assertNotNull(dto);
//        assertEquals("1", dto.getId());
//    }
//
//    @Test
//    public void shouldReturnAllMovies() {
//        //given
//        Movie movie1 = new Movie();
//        movie1.setTitle("Title1");
//        Movie movie2 = new Movie();
//        movie2.setTitle("Title2");
//        when(movieJpaRepository.findAll()).thenReturn(List.of(movie1, movie2));
//
//        //when
//        List<MovieDto> result = movieServiceImpl.getAllMovies();
//
//        //then
//        assertEquals(2, result.size());
//        assertEquals("Title1", result.get(0).getTitle());
//        assertEquals("Title2", result.get(1).getTitle());
//    }
//
//    @Test
//    public void shouldReturnMovieIdWhenCreated() {
//        //given
//        MovieDto dto = MovieDto.builder().title("Title").build();
//        Movie movieSaved = new Movie();
//        movieSaved.setTitle("Title");
//        movieSaved.setId("1");
//        when(movieJpaRepository.save(any(Movie.class))).thenReturn(movieSaved);
//
//        //when
//        String id = movieServiceImpl.addMovie(dto);
//
//        //then
//        assertEquals("1", id);
//    }
//
//    @Test
//    public void shouldUpdateMovieWhenExists() {
//        //given
//        String id = "1";
//        MovieDto dto = new MovieDto();
//        dto.setTitle("Updated Title");
//        Movie existingMovie = new Movie();
//        existingMovie.setId(id);
//
//        when(movieJpaRepository.findById(id)).thenReturn(Optional.of(existingMovie));
//
//        //when
//        movieServiceImpl.updateMovie(dto, id);
//
//        //then
//        assertEquals(id, dto.getId());
//    }
//
//    @Test
//    public void shouldDeleteMovieWhenExists() {
//        //given
//        String id = "1";
//        Movie movie = new Movie();
//        when(movieJpaRepository.findById("1")).thenReturn(Optional.of(movie));
//
//        //when
//        movieServiceImpl.deleteMovie(id);
//
//        //then
//        verify(movieJpaRepository).delete(movie);
//    }
//
//    @Test
//    public void shouldThrowExceptionWhenMovieDoesNotExist() {
//        //given
//        MovieDto dto = new MovieDto();
//        when(movieJpaRepository.findById("1")).thenReturn(Optional.empty());
//
//        //then
//        assertThrows(ResourceNotFoundException.class, () -> movieServiceImpl.getMovieWithActorsById("1"));
//        assertThrows(ResourceNotFoundException.class, () -> movieServiceImpl.updateMovie(dto, "1"));
//        assertThrows(ResourceNotFoundException.class, () -> movieServiceImpl.deleteMovie("1"));
//    }
//}