package pjatk.sri02.model;

import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDate;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieDto extends RepresentationModel<MovieDto> {

    private String id;

    @NotBlank(message = "title should not be empty")
    private String title;

    @NotBlank(message = "publishing date should not be empty")
    private LocalDate publishingDate;

    @NotBlank(message = "description should not be empty")
    private String description;

    private String director;

    private Double rating;
}
