package pjatk.sri02.mapper;

import org.springframework.stereotype.Component;
import pjatk.sri02.common.persistance.Movie;
import pjatk.sri02.common.persistance.MovieActor;
import pjatk.sri02.model.ActorDto;
import pjatk.sri02.model.MovieDto;
import pjatk.sri02.model.MovieWithActorsDto;

import java.util.List;
import java.util.Optional;

@Component
public class MovieMapper {

    public MovieDto mapMovieToDto(Movie movie) {
        return MovieDto.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .publishingDate(movie.getPublishingDate())
                .description(movie.getDescription())
                .director(movie.getDirector())
                .rating(movie.getRating())
                .build();
    }

    public Movie mapDtoToMovie(MovieDto movieDto) {
        Movie movie = new Movie();
        Optional.ofNullable(movieDto.getId()).ifPresent(movie::setId);
        Optional.ofNullable(movieDto.getTitle()).ifPresent(movie::setTitle);
        Optional.ofNullable(movieDto.getPublishingDate()).ifPresent(movie::setPublishingDate);
        Optional.ofNullable(movieDto.getDescription()).ifPresent(movie::setDescription);
        Optional.ofNullable(movieDto.getDirector()).ifPresent(movie::setDirector);
        Optional.ofNullable(movieDto.getRating()).ifPresent(movie::setRating);
        return movie;
    }

    public MovieWithActorsDto mapMovieToDtoWithActors(Movie movie) {
        List<ActorDto> actorDtos = movie.getMovieActors().stream()
                .map(this::mapActorToDto)
                .toList();

        return MovieWithActorsDto.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .actors(actorDtos)
                .build();
    }

    public ActorDto mapActorToDto(MovieActor movieActor) {
        return ActorDto.builder()
                .firstName(movieActor.getActor().getFirstName())
                .lastName(movieActor.getActor().getLastName())
                .birthDate(movieActor.getActor().getBirthDate())
                .role(movieActor.getRoleName())
                .build();
    }
}
