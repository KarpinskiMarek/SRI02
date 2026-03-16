package pjatk.sri02.model;

import lombok.*;

import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieWithActorsDto {
    private String id;
    private String title;
    private List<ActorDto> actors;
}
