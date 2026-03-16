package pjatk.sri02.service.api;

import pjatk.sri02.model.ActorDto;

import java.util.List;

public interface ActorService {

    ActorDto getActorById(String actorId);

    List<ActorDto> getAllActors();

    String addActor(ActorDto actorDto);

    void updateActor(ActorDto actorDto, String actorId);

    void deleteActor(String actorId);
}
