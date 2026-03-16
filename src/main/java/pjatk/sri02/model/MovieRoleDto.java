package pjatk.sri02.model;

import lombok.*;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieRoleDto {
    private String movieId;
    private String title;
    private String role;
}
