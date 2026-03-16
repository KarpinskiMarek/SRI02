package pjatk.sri02.common.persistance;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import pjatk.sri02.common.AbstractEntity;

import java.time.LocalDate;

@Entity
@Getter
@Setter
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
}
