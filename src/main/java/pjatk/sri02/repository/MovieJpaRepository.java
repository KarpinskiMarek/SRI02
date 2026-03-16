package pjatk.sri02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pjatk.sri02.common.persistance.Movie;

import java.util.Optional;

@Repository
public interface MovieJpaRepository extends JpaRepository<Movie,String> {

    @Override
    Optional<Movie> findById(String s);

    @Query("""
            from Movie as m left join fetch m.movieActors where m.id=:actorId
            """)
    Optional<Movie> findMovieWithActors(@Param("actor_id") String actorId);
}
