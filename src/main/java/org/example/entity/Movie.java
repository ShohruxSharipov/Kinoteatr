package org.example.entity;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@ToString
public class Movie {
    private Integer id;
    private String title;
    private String genre;
    private Integer durationMinutes;
    private Integer ageLimit;
    private String poster;
}
