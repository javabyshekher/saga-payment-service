package in.ashokit.app.repository;

import in.ashokit.app.entity.Outbox;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OutboxRepository extends JpaRepository<Outbox,  Long> {
    List<Outbox> findByPublishedFalse();
}
