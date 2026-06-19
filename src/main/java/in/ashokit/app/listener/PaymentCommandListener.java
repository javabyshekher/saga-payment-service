package in.ashokit.app.listener;

import in.ashokit.app.dto.ProcessPaymentCommand;
import in.ashokit.app.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.ObjectMapper;

@Component
@RequiredArgsConstructor
public class PaymentCommandListener {
    private final PaymentService paymentService;

    private final ObjectMapper mapper = new ObjectMapper();

    @KafkaListener(
            topics = "payment-commands",
            groupId = "payment-group"
    )
    public void consumePayment(String json) {
        ProcessPaymentCommand command = mapper.readValue(json, ProcessPaymentCommand.class);
        paymentService.processPayment(command);
    }
}
