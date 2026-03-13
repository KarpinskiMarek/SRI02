package pjatk.sri02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pjatk.sri02.common.persistance.Movie;

import java.util.Optional;

@Repository
public interface MovieJpaRepository extends JpaRepository<Movie,String> {

    @Override
    Optional<Movie> findById(String s);
}
