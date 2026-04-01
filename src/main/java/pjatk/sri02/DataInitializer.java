package pjatk.sri02;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import pjatk.sri02.common.persistance.Actor;
import pjatk.sri02.common.persistance.Movie;
import pjatk.sri02.common.persistance.MovieActor;
import pjatk.sri02.repository.ActorJpaRepository;
import pjatk.sri02.repository.MovieJpaRepository;

import java.time.LocalDate;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements ApplicationRunner {

    private final MovieJpaRepository movieJpaRepository;
    private final ActorJpaRepository actorJpaRepository;

    @Override
    public void run(ApplicationArguments args) {
        Movie departed = Movie.builder()
                .title("The Departed")
                .description("The Massachusetts State Police wage war on organized crime, placing intense pressure on both men as they live double lives")
                .director("Martin Scorsese")
                .publishingDate(LocalDate.of(2006, 10, 6))
                .rating(8.5)
                .build();

        Movie inception = Movie.builder()
                .title("Inception")
                .description("A thief who steals corporate secrets through the use of dream-sharing technology.")
                .director("Christopher Nolan")
                .publishingDate(LocalDate.of(2010, 7, 16))
                .rating(8.8)
                .build();

        Movie bourne = Movie.builder()
                .title("The Bourne Identity")
                .description("A man is picked up by a fishing boat, bullet-riddled and suffering from amnesia.")
                .director("Doug Liman")
                .publishingDate(LocalDate.of(2002, 6, 14))
                .rating(7.9)
                .build();

        Actor dicaprio = Actor.builder()
                .firstName("Leonardo")
                .lastName("DiCaprio")
                .birthDate(LocalDate.of(1974, 11, 11))
                .build();

        Actor damon = Actor.builder()
                .firstName("Matt")
                .lastName("Damon")
                .birthDate(LocalDate.of(1970, 10, 8))
                .build();

        actorJpaRepository.saveAll(List.of(dicaprio, damon));

        MovieActor departedDicaprio = new MovieActor("Billy Costigan", departed, dicaprio);
        MovieActor departedDamon = new MovieActor("Colin Sullivan", departed, damon);
        MovieActor inceptionDicaprio = new MovieActor("Cobb", inception, dicaprio);
        MovieActor bourneDamon = new MovieActor("Jason Bourne", bourne, damon);

        departed.getMovieActors().add(departedDicaprio);
        departed.getMovieActors().add(departedDamon);
        inception.getMovieActors().add(inceptionDicaprio);
        bourne.getMovieActors().add(bourneDamon);

        dicaprio.getMovieActors().add(departedDicaprio);
        dicaprio.getMovieActors().add(inceptionDicaprio);
        damon.getMovieActors().add(departedDamon);
        damon.getMovieActors().add(bourneDamon);

        movieJpaRepository.saveAll(List.of(departed, inception, bourne));
    }
}
