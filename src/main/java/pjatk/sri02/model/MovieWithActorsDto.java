package pjatk.sri02.model;

import lombok.*;
import org.springframework.hateoas.RepresentationModel;

import java.util.List;

@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MovieWithActorsDto extends RepresentationModel<MovieWithActorsDto> {
    private String id;
    private String title;
    private List<ActorDto> actors;
}
