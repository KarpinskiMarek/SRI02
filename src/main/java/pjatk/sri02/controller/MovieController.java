package pjatk.sri02.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.Link;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pjatk.sri02.model.ActorDto;
import pjatk.sri02.model.MovieDto;
import pjatk.sri02.model.MovieWithActorsDto;
import pjatk.sri02.service.api.MovieService;

import java.net.URI;
import java.util.Collection;

@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    @GetMapping("/{movieId}")
    public ResponseEntity<MovieWithActorsDto> getMovieWithActors(@PathVariable String movieId) {
        return new ResponseEntity<>(movieService.getMovieWithActorsById(movieId), HttpStatus.OK);
    }

    @GetMapping(path = "/{movieId}/actors", produces = {"application/hal+json"})
    public ResponseEntity<Collection<ActorDto>> getActorsByMovieId(@PathVariable String movieId) {
        return ResponseEntity.status(HttpStatus.OK).body(movieService.getActorsByMovieId(movieId));
    }

    @GetMapping(produces = {"application/hal+json"})
    public ResponseEntity<CollectionModel<MovieDto>> getAllMovies() {
        return new ResponseEntity<>(movieService.getAllMovies(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<MovieDto> addMovie(@RequestBody MovieDto movieDto) {
        String id = movieService.addMovie(movieDto);
        HttpHeaders headers = new HttpHeaders();
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(id)
                .toUri();
        headers.setLocation(location);
        return new ResponseEntity<>(headers, HttpStatus.CREATED);
    }

    @PostMapping("/{movieId}/movies/{actorId}")

    @DeleteMapping("/{movieId}/movies/{actorId}")


    @PutMapping("/{movieId}")
    public ResponseEntity<?> updateMovie(@RequestBody MovieDto movieDto,
                                         @PathVariable String movieId) {
        movieService.updateMovie(movieDto, movieId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{movieId}")
    public ResponseEntity<?> deleteMovie(@PathVariable String movieId) {
        movieService.deleteMovie(movieId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
