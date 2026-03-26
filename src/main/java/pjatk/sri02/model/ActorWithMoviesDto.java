package pjatk.sri02.model;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActorWithMoviesDto {
    private String id;
    private String firstName;
    private String lastName;
    private LocalDate birthDate;
    private List<MovieRoleDto> movies;
}
