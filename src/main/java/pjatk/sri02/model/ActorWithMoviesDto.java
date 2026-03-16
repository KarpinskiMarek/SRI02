package pjatk.sri02.model;

import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ActorWithMoviesDto {
    private String id;
    private String name;
    private List<MovieRoleDto> movies;
}
