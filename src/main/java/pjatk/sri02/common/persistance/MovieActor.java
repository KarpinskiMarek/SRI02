package pjatk.sri02.common.persistance;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import pjatk.sri02.common.AbstractEntity;

@Getter
@Setter
@Entity
@Table(name = "movie_actor")
@NoArgsConstructor
@AllArgsConstructor
public class MovieActor extends AbstractEntity {

    @Column(name = "role_name")
    private String roleName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "movie_id", nullable = false)
    private Movie movie;

    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "actor_id", nullable = false)
    private Actor actor;
}
