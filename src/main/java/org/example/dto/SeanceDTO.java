package org.example.dto;

import lombok.*;

import java.sql.Timestamp;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class SeanceDTO {
    private Integer movieId;
    private String startTime;
    private String hall;
    private Double price;
    private Integer totalSeats;
}
