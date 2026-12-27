package org.example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MovieDTO {
    @NotBlank
    private String title;
    @NotBlank
    private String genre;
    @Positive
    private Integer durationMinutes;
    private Integer ageLimit;
    private String poster;
}
