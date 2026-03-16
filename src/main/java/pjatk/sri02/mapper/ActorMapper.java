package pjatk.sri02.mapper;

import org.springframework.stereotype.Component;
import pjatk.sri02.common.persistance.Actor;
import pjatk.sri02.common.persistance.MovieActor;
import pjatk.sri02.model.ActorDto;
import pjatk.sri02.model.ActorWithMoviesDto;
import pjatk.sri02.model.MovieDto;
import pjatk.sri02.model.MovieRoleDto;

import java.util.List;

@Component
public class ActorMapper {

    public ActorDto mapActorToDto(Actor actor) {
        return ActorDto.builder()
                .id(actor.getId())
                .name(actor.getName())
                .build();
    }

    public ActorWithMoviesDto mapActorToActorWithMoviesDto(Actor actor) {
        List<MovieRoleDto> movieDtos = actor.getMovieActors().stream()
                .map(this::mapMovieToDto)
                .toList();

        return ActorWithMoviesDto.builder()
                .id(actor.getId())
                .name(actor.getName())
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
