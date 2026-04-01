package pjatk.sri02.common.exceptionhandling;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Getter
@Builder
@AllArgsConstructor
public class ValidationErrorMessage {

    @Builder.Default
    private LocalDateTime occurrenceDateTime = LocalDateTime.now();

    private Map<String, List<String>> errors;

}
