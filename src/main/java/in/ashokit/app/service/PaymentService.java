package in.ashokit.app.service;

import in.ashokit.app.dto.ProcessPaymentCommand;
import in.ashokit.app.entity.Outbox;
import in.ashokit.app.entity.Payment;
import in.ashokit.app.event.PaymentCompletedEvent;
import in.ashokit.app.event.PaymentFailedEvent;
import in.ashokit.app.repository.OutboxRepository;
import in.ashokit.app.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final PaymentRepository paymentRepository;
    private final OutboxRepository outboxRepository;
    private final ObjectMapper mapper = new ObjectMapper();

    @Transactional
    public void processPayment(ProcessPaymentCommand command) {
        boolean paymentSuccess = true;
        if (command.getAmount() > 100000)
            paymentSuccess = false;

        if (!paymentSuccess) {
            PaymentFailedEvent failed = new PaymentFailedEvent(command.getOrderId(), "PAYMENT_DECLINED");
            saveOutbox(command.getOrderId(), mapper.writeValueAsString(failed));
            return;
        }
        Payment payment = new Payment();
        payment.setOrderId(command.getOrderId());
        payment.setAmount(command.getAmount());
        payment.setStatus("COMPLETED");
        paymentRepository.save(payment);

        PaymentCompletedEvent event = new PaymentCompletedEvent(command.getOrderId());
        saveOutbox(command.getOrderId(), mapper.writeValueAsString(event));
    }

    private void saveOutbox(Long orderId, String payload) {
        Outbox outbox = new Outbox();
        outbox.setAggregateId(orderId.toString());
        outbox.setPayload(payload);
        outbox.setPublished(false);
        outboxRepository.save(outbox);
    }
}
