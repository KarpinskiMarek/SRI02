package pjatk.sri02.common.exceptionhandling;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Getter
@Builder
@AllArgsConstructor
public class ValidationErrorMessage {
    private HttpStatus status;

    private LocalDateTime occurrenceDateTime;

    private Map<String, List<String>> errors;

}
