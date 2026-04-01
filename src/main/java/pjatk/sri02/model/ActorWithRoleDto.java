package pjatk.sri02.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import lombok.*;
import org.springframework.hateoas.RepresentationModel;

import java.time.LocalDate;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActorWithRoleDto extends RepresentationModel<ActorWithRoleDto> {

    private String id;

    @NotBlank(message = "first name should not be empty")
    private String firstName;

    @NotBlank(message = "last name should not be empty")
    private String lastName;

    @NotNull(message = "birth date should not be empty")
    @Past(message = "birth date can not be from the future")
    private LocalDate birthDate;

    private String role;
}
