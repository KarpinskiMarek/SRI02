package pjatk.sri02.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pjatk.sri02.common.exceptionhandling.ResourceNotFoundException;
import pjatk.sri02.common.persistance.Actor;
import pjatk.sri02.mapper.ActorMapper;
import pjatk.sri02.model.ActorDto;
import pjatk.sri02.repository.ActorJpaRepository;
import pjatk.sri02.service.api.ActorService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ActorServiceImpl implements ActorService {

    private final ActorJpaRepository actorJpaRepository;
    private final ActorMapper actorMapper;

    @Override
    public ActorDto getActorById(String actorId) {
        return actorMapper.mapActorToDto(findActorById(actorId));
    }

    @Override
    public List<ActorDto> getAllActors() {
        return List.of();
    }

    @Override
    public String addActor(ActorDto actorDto) {
        return "";
    }

    @Override
    public void updateActor(ActorDto actorDto, String actorId) {

    }

    @Override
    public void deleteActor(String actorId) {

    }

    private Actor findActorById(String id) {
        return actorJpaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Movie of id: " + id + " has not been found"));
    }
}
