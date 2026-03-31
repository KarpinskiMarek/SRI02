package pjatk.sri02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pjatk.sri02.common.exceptionhandling.ResourceNotFoundException;
import pjatk.sri02.common.persistance.Movie;

import java.util.Optional;

import static pjatk.sri02.common.exceptionhandling.ErrorConstants.MOVIE_NOT_FOUND_MESSAGE;

@Repository
public interface MovieJpaRepository extends JpaRepository<Movie, String> {

    default Movie findByIdOrThrow(String movieId) {
        return findById(movieId).orElseThrow(() ->
                new ResourceNotFoundException(String.format(MOVIE_NOT_FOUND_MESSAGE, movieId)));
    }

    @Query("""
            from Movie as m left join fetch m.movieActors where m.id=:movieId
            """)
    Optional<Movie> findMovieWithActors(@Param("movieId") String movieId);

}
