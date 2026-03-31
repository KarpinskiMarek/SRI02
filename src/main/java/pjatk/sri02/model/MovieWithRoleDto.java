package pjatk.sri02.model;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDate;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieWithRoleDto extends RepresentationModel<MovieWithRoleDto> {
    private String id;
    private String title;
    private LocalDate publishingDate;
    private String description;
    private String director;
    private Double rating;
    private String role;
}
