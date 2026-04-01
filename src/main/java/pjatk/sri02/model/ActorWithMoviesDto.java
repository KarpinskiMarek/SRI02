package pjatk.sri02.model;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDate;
import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActorWithMoviesDto extends RepresentationModel<ActorWithMoviesDto> {
    private String id;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private List<MovieWithRoleDto> movies;
}
