package sanjay.dto;

import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Data
@Setter
@Getter
@RequiredArgsConstructor
public class PaymentDTO {
    private Long id;
    private String accountName;
    private float amount;
}
