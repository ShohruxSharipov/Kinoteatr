package org.example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.sql.Timestamp;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class SeanceDTO {
    @NotNull(message = "movieId can't be null !")
    private Integer movieId;
    @NotBlank
    private String startTime;
    @NotBlank
    private String hall;
    @Positive
    private Double price;
    @Positive
    private Integer totalSeats;
}
