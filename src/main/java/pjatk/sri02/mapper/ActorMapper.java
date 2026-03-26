package pjatk.sri02.mapper;

import org.springframework.stereotype.Component;
import pjatk.sri02.common.persistance.Actor;
import pjatk.sri02.common.persistance.MovieActor;
import pjatk.sri02.model.ActorDto;
import pjatk.sri02.model.ActorWithMoviesDto;
import pjatk.sri02.model.MovieRoleDto;

import java.util.List;
import java.util.Optional;

@Component
public class ActorMapper {

    public ActorDto mapActorToDto(Actor actor) {
        return ActorDto.builder()
                .id(actor.getId())
                .firstName(actor.getFirstName())
                .lastName(actor.getLastName())
                .birthDate(actor.getBirthDate())
                .build();
    }

    public Actor mapDtoToActor(ActorDto actorDto) {
        Actor actor = new Actor();
        Optional.ofNullable(actorDto.getId()).ifPresent(actor::setId);
        Optional.ofNullable(actorDto.getFirstName()).ifPresent(actor::setFirstName);
        Optional.ofNullable(actorDto.getLastName()).ifPresent(actor::setLastName);
        Optional.ofNullable(actorDto.getBirthDate()).ifPresent(actor::setBirthDate);
        return actor;
    }

    public ActorWithMoviesDto mapActorToActorWithMoviesDto(Actor actor) {
        List<MovieRoleDto> movieDtos = actor.getMovieActors().stream()
                .map(this::mapMovieToDto)
                .toList();

        return ActorWithMoviesDto.builder()
                .id(actor.getId())
                .firstName(actor.getFirstName())
                .lastName(actor.getLastName())
                .birthDate(actor.getBirthDate())
                .movies(movieDtos)
                .build();
    }

    private MovieRoleDto mapMovieToDto(MovieActor movieActor) {
        return MovieRoleDto.builder()
                .movieId(movieActor.getMovie().getId())
                .title(movieActor.getMovie().getTitle())
                .role(movieActor.getRoleName())
                .build();
    }

}