package pjatk.sri02.mapper;

import org.springframework.stereotype.Component;
import pjatk.sri02.common.persistance.Actor;
import pjatk.sri02.common.persistance.MovieActor;
import pjatk.sri02.model.ActorDto;
import pjatk.sri02.model.ActorWithRoleDto;
import pjatk.sri02.model.ActorWithMoviesDto;
import pjatk.sri02.model.MovieWithRoleDto;

import java.util.List;
import java.util.Optional;

@Component
public class ActorMapper {

    public ActorWithRoleDto mapActorWithRoleToDto(MovieActor movieActor) {
        Actor actor = movieActor.getActor();

        return ActorWithRoleDto.builder()
                .id(actor.getId())
                .firstName(actor.getFirstName())
                .lastName(actor.getLastName())
                .birthDate(actor.getBirthDate())
                .role(movieActor.getRoleName())
                .build();
    }

    public ActorDto mapActorToDto(Actor actor) {
        return ActorDto.builder()
                .id(actor.getId())
                .firstName(actor.getFirstName())
                .lastName(actor.getLastName())
                .birthDate(actor.getBirthDate())
                .build();
    }

    public Actor mapDtoToActor(ActorWithRoleDto actorWithRoleDto) {
        Actor actor = new Actor();
        Optional.ofNullable(actorWithRoleDto.getId()).ifPresent(actor::setId);
        Optional.ofNullable(actorWithRoleDto.getFirstName()).ifPresent(actor::setFirstName);
        Optional.ofNullable(actorWithRoleDto.getLastName()).ifPresent(actor::setLastName);
        Optional.ofNullable(actorWithRoleDto.getBirthDate()).ifPresent(actor::setBirthDate);
        return actor;
    }

    public ActorWithMoviesDto mapToActorWithMoviesDto(Actor actor) {
        List<MovieWithRoleDto> movieDtos = actor.getMovieActors().stream()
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

    private MovieWithRoleDto mapMovieToDto(MovieActor movieActor) {
        return MovieWithRoleDto.builder()
                .id(movieActor.getMovie().getId())
                .title(movieActor.getMovie().getTitle())
                .publishingDate(movieActor.getMovie().getPublishingDate())
                .description(movieActor.getMovie().getDescription())
                .director(movieActor.getMovie().getDirector())
                .rating(movieActor.getMovie().getRating())
                .role(movieActor.getRoleName())
                .build();
    }

}