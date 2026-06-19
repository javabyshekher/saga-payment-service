package in.ashokit.app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "t_payments_outbox")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Outbox {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String aggregateId;

    @Lob
    private String payload;

    private boolean published;
}
