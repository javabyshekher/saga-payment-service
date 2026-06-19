package in.ashokit.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class ProcessPaymentCommand {
    private Long orderId;
    private Double amount;
}
