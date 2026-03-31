package pjatk.sri02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import pjatk.sri02.common.exceptionhandling.ResourceNotFoundException;
import pjatk.sri02.common.persistance.Actor;

import java.util.Optional;

import static pjatk.sri02.common.exceptionhandling.ErrorConstants.ACTOR_NOT_FOUND_MESSAGE;

@Repository
public interface ActorJpaRepository extends JpaRepository<Actor, String> {

    default Actor findByIdOrThrow(String id) {
        return findById(id).orElseThrow(() ->
                new ResourceNotFoundException(String.format(ACTOR_NOT_FOUND_MESSAGE, id)));
    }

    @Query("""
            from Actor as a left join fetch a.movieActors where a.id = :actorId
            """)
    Optional<Actor> findActorWithMoviesById(@Param("actorId") String actorId);

}
