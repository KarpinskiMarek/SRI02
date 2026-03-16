package pjatk.sri02.model;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActorDto {

    private String id;

    @NotBlank
    private String name;

    private String role;
}
