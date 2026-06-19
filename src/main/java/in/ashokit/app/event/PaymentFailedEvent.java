package in.ashokit.app.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class PaymentFailedEvent {
    private Long orderId;
    private String reason;
}
