package pjatk.sri02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pjatk.sri02.common.persistance.Actor;

@Repository
public interface ActorJpaRepository extends JpaRepository<Actor, String> {
}
