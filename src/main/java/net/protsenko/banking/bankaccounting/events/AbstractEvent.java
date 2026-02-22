package net.protsenko.banking.bankaccounting.events;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.protsenko.banking.bankaccounting.domain.model.ObjectConverter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Getter
@Setter
@NoArgsConstructor
@Table(name = "events")
public abstract class AbstractEvent implements Event{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JdbcTypeCode(SqlTypes.VARCHAR)
    private UUID aggregateId;

    @Enumerated(EnumType.STRING)
    private EventType eventType;

    @CreationTimestamp
    private LocalDateTime timestamp;

    @Convert(converter = ObjectConverter.class)
    @JdbcTypeCode(SqlTypes.JSON)
    private Object payload;

    public AbstractEvent(UUID aggregateId, EventType eventType, Object payload) {
        this.aggregateId = aggregateId;
        this.eventType = eventType;
        this.payload = payload;
    }
}
