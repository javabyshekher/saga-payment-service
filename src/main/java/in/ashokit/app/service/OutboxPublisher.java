package in.ashokit.app.service;

import in.ashokit.app.entity.Outbox;
import in.ashokit.app.repository.OutboxRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OutboxPublisher {
    private final OutboxRepository outboxRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Scheduled(fixedDelay = 10000)
    public void publishEvent() {

        List<Outbox>  outboxList = outboxRepository.findByPublishedFalse();

        for(Outbox outbox : outboxList) {
            kafkaTemplate.send("payment-events", outbox.getPayload());
            outbox.setPublished(true);
            outboxRepository.save(outbox);
        }

    }

}
