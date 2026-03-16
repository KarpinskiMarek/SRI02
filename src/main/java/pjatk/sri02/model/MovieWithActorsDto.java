package pjatk.sri02.model;

import lombok.*;

import java.util.Set;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieWithActorsDto {
    private String id;
    private String title;
    private Set<ActorDto> actors;
}
