package pjatk.sri02.service.api;

import org.springframework.hateoas.CollectionModel;
import pjatk.sri02.model.ActorDto;
import pjatk.sri02.model.ActorWithRoleDto;
import pjatk.sri02.model.ActorWithMoviesDto;

import java.util.List;

public interface ActorService {

    ActorWithMoviesDto getActorWithMoviesById(String actorId);

    CollectionModel<ActorDto> getAllActors();

    List<ActorWithRoleDto> getActorsByMovieId(String movieId);

    String addActor(ActorDto actorDto);

    void updateActor(ActorDto actorDto, String actorId);

    void deleteActor(String actorId);
}
