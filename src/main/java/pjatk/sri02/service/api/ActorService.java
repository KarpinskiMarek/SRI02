package pjatk.sri02.service.api;

import pjatk.sri02.model.ActorDto;
import pjatk.sri02.model.ActorWithMoviesDto;

import java.util.List;

public interface ActorService {

    ActorWithMoviesDto getActorWithMoviesById(String actorId);

    List<ActorDto> getAllActors();

    String addActor(ActorDto actorDto);

    void updateActor(ActorDto actorDto, String actorId);

    void deleteActor(String actorId);
}
