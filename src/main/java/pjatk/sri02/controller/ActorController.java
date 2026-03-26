package pjatk.sri02.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pjatk.sri02.model.ActorDto;
import pjatk.sri02.model.ActorWithMoviesDto;
import pjatk.sri02.service.api.ActorService;

import java.net.URI;
import java.util.Collection;

@RestController
@RequestMapping("/actors")
@RequiredArgsConstructor
public class ActorController {

    private final ActorService actorService;

    @GetMapping("/{actorId}")
    public ResponseEntity<ActorWithMoviesDto> getActorWithMovies(@PathVariable String actorId) {
        return new ResponseEntity<>(actorService.getActorWithMoviesById(actorId), HttpStatus.OK);
    }

    @GetMapping()
    public ResponseEntity<Collection<ActorDto>> getAllActors() {
        return new ResponseEntity<>(actorService.getAllActors(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<ActorDto> createActor(@RequestBody ActorDto actorDto) {
        String id = actorService.addActor(actorDto);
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
                                                @RequestBody ActorDto actorDto) {
        actorService.updateActor(actorDto, actorId);
        return new ResponseEntity<>(actorDto, HttpStatus.NO_CONTENT);
    }

    @DeleteMapping("/{actorId}")
    public ResponseEntity<?> deleteActor(@PathVariable String actorId) {
        actorService.deleteActor(actorId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
