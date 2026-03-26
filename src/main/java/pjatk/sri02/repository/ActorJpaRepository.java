package pjatk.sri02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pjatk.sri02.common.persistance.Actor;

import java.util.List;
import java.util.Optional;

@Repository
public interface ActorJpaRepository extends JpaRepository<Actor, String> {

    @Override
    Optional<Actor> findById(String id);

    @Query("""
            from Actor as a left join fetch a.movieActors where a.id = :actorId
            """)
    Optional<Actor> findActorWithMoviesById(@Param("actorId") String actorId);

    @Query("""
            select ma.actor from MovieActor as ma where ma.movie.id = :movieId
            """)
    List<Actor> findActorsByMovieId(@Param("movieId") String movieId);
}
