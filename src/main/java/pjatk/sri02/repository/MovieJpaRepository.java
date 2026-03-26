package pjatk.sri02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pjatk.sri02.common.persistance.Movie;
import pjatk.sri02.common.persistance.MovieActor;

import java.util.List;
import java.util.Optional;

@Repository
public interface MovieJpaRepository extends JpaRepository<Movie,String> {

    @Override
    Optional<Movie> findById(String id);

    @Query("""
            from Movie as m left join fetch m.movieActors where m.id=:movieId
            """)
    Optional<Movie> findMovieWithActors(@Param("movieId") String movieId);

    @Query("""
            select ma from MovieActor ma join fetch ma.actor where ma.movie.id = :movieId
            """)
    List<MovieActor> findMovieActorsWithDataByMovieId(@Param("movieId") String movieId);
}
