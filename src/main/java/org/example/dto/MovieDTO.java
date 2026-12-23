package org.example.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MovieDTO {
    private String title;
    private String genre;
    private Integer durationMinutes;
    private Integer ageLimit;
    private String poster;
}
