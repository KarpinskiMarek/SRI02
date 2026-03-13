package pjatk.sri02.model;

import java.time.LocalDate;

public record MovieDto(String title, LocalDate publishingDate, String description, String director, Double rating) {
}
