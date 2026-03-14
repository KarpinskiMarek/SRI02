package pjatk.sri02.model;

import lombok.*;

import java.time.LocalDate;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieDto {
    private String id;
    private String title;
    private LocalDate publishingDate;
    private String description;
    private String director;
    private Double rating;
}
