package pjatk.sri02.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.CollectionModel;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pjatk.sri02.model.ActorDto;
import pjatk.sri02.model.ActorWithMoviesDto;
import pjatk.sri02.model.ActorWithRoleDto;
import pjatk.sri02.model.MovieWithRoleDto;
import pjatk.sri02.service.api.ActorService;
import pjatk.sri02.service.api.MovieService;

import java.net.URI;
import java.util.Collection;

@RestController
@RequestMapping("/actors")
@RequiredArgsConstructor
public class ActorController {

    private final ActorService actorService;
    private final MovieService movieService;

    @GetMapping("/{actorId}")
    public ResponseEntity<ActorWithMoviesDto> getActorWithMovies(@PathVariable String actorId) {
        return new ResponseEntity<>(actorService.getActorWithMoviesById(actorId), HttpStatus.OK);
    }

    @GetMapping(produces = {"application/hal+json"})
    public ResponseEntity<CollectionModel<ActorDto>> getAllActors() {
        return new ResponseEntity<>(actorService.getAllActors(), HttpStatus.OK);
    }

    @GetMapping(path = "/{actorId}/movies", produces = {"application/hal+json"})
    public ResponseEntity<Collection<MovieWithRoleDto>> getMoviesByActorId(@PathVariable String actorId) {
        return ResponseEntity.status(HttpStatus.OK).body(movieService.getMoviesByActorId(actorId));
    }

    @PostMapping
    public ResponseEntity<ActorWithRoleDto> createActor(@Valid @RequestBody ActorWithRoleDto actorWithRoleDto) {
        String id = actorService.addActor(actorWithRoleDto);
        HttpHeaders headers = new HttpHeaders();
        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(id)
                .toUri();
        headers.setLocation(location);
        return new ResponseEntity<>(headers, HttpStatus.CREATED);
    }

    @PutMapping("/{actorId}")
    public ResponseEntity<?> updateActor(@PathVariable String actorId,
                                         @Valid @RequestBody ActorWithRoleDto actorWithRoleDto) {
        actorService.updateActor(actorWithRoleDto, actorId);
        return new ResponseEntity<>(actorWithRoleDto, HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{actorId}")
    public ResponseEntity<?> deleteActor(@PathVariable String actorId) {
        actorService.deleteActor(actorId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
