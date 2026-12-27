package org.example.entity;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Ticket {
    private Integer id;
    private Seance seance;
    private String customerName;
    private String phone;
    private Integer quantity;
}
