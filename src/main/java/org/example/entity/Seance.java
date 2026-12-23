package org.example.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.sql.Timestamp;

@Getter
@Setter
@Builder
@ToString
public class Seance {
    private Integer id;
    private Movie movie;
    private String startTime;
    private String hall;
    private Double price;
    private Integer totalSeats;
}
