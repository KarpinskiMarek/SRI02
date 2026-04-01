package pjatk.sri02.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pjatk.sri02.model.ActorWithRoleDto;
import pjatk.sri02.model.MovieDto;
import pjatk.sri02.model.MovieWithActorsDto;
import pjatk.sri02.service.api.ActorService;
import pjatk.sri02.service.api.MovieService;

import java.net.URI;
import java.util.Collection;

@Validated
@RestController
@RequestMapping("/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;
    private final ActorService actorService;

    @GetMapping("/{movieId}")
    public ResponseEntity<MovieWithActorsDto> getMovieWithActors(@PathVariable String movieId) {
        return new ResponseEntity<>(movieService.getMovieWithActorsById(movieId), HttpStatus.OK);
    }

    @GetMapping(produces = {"application/hal+json"})
    public ResponseEntity<CollectionModel<MovieDto>> getAllMovies() {
        return new ResponseEntity<>(movieService.getAllMovies(), HttpStatus.OK);
    }

    @GetMapping(path = "/{movieId}/actors", produces = {"application/hal+json"})
    public ResponseEntity<Collection<ActorWithRoleDto>> getActorsByMovieId(@PathVariable String movieId) {
        return ResponseEntity.status(HttpStatus.OK).body(actorService.getActorsByMovieId(movieId));
    }

    @PostMapping
    public ResponseEntity<MovieDto> addMovie(@Valid  @RequestBody MovieDto movieDto) {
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

    @PutMapping("/{movieId}/actors/{actorId}")
    public ResponseEntity<String> addActorToMovie(@PathVariable String movieId, @PathVariable String actorId,
            @RequestParam @NotBlank(message = "Role name cannot be empty") String roleName) {
        movieService.addActorToMovie(movieId, actorId, roleName);
        return ResponseEntity.ok("Actor with id: " + actorId + " has been added to movie with id: " + movieId);
    }

    @DeleteMapping("/{movieId}/actors/{actorId}")
    public ResponseEntity<String> deleteActorFromMovie(@PathVariable String movieId, @PathVariable String actorId) {
        movieService.deleteActorFromMovie(movieId, actorId);
        return ResponseEntity.ok("Association between actor " + actorId + " and movie " + movieId + " has been removed");
    }


    @PutMapping("/{movieId}")
    public ResponseEntity<?> updateMovie(@Valid @RequestBody MovieDto movieDto,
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
