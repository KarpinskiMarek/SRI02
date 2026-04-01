package pjatk.sri02.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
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
    @Size(min = 2, max = 255)
    private String title;

    @NotNull(message = "publishing date should not be empty")
    @Past(message = "birth date can not be from the future")
    private LocalDate publishingDate;

    @NotBlank(message = "description should not be empty")
    private String description;

    private String director;

    private Double rating;
}
