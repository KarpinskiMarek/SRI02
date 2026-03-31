package pjatk.sri02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pjatk.sri02.common.persistance.MovieActor;

import java.util.List;

@Repository
public interface MovieActorJpaRepository extends JpaRepository<MovieActor, String> {

    @Query("""
                select ma from MovieActor ma
                join fetch ma.actor
                where ma.movie.id = :movieId
            """)
    List<MovieActor> findAllByMovieId(@Param("movieId") String movieId);

    @Query("""
            select ma from MovieActor ma
            join fetch ma.movie
            where ma.actor.id = :actorId
            """)
    List<MovieActor> findAllByActorId(@Param("actorId") String actorId);

    long deleteByMovieIdAndActorId(String movieId, String actorId);
}
