package org.example.dto;

import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.format.annotation.NumberFormat;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class TicketDTO {
    @NotNull(message = "Seance id can not be null !")
    private Integer seanceId;
    @NotBlank @Size(min = 3, message = "Enter valid name !")
    private String customerName;
    @NumberFormat @Size(min = 7, message = "Enter valid phone number")
    private String phone;
    @Positive @Max(value = 10, message = "You can't buy more then 10")
    private Integer quantity;
}
