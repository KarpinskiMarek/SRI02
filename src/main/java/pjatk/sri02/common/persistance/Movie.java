package pjatk.sri02.common.persistance;

import jakarta.persistence.*;
import lombok.*;
import pjatk.sri02.common.AbstractEntity;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@Builder
@Table(name = "movie")
@NoArgsConstructor
@AllArgsConstructor
public class Movie extends AbstractEntity {

    @Column(name = "title")
    private String title;

    @Column(name = "publishing_date")
    private LocalDate publishingDate;

    @Column(name = "description")
    private String description;

    @Column(name = "director")
    private String director;

    @Column(name = "rating")
    private Double rating;

    @Builder.Default
    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<MovieActor> movieActors = new HashSet<>();
}
