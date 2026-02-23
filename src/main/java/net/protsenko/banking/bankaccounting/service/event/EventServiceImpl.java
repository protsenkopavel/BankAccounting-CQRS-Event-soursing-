package net.protsenko.banking.bankaccounting.service.event;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.events.AbstractEvent;
import net.protsenko.banking.bankaccounting.repository.EventRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
    private final EventRepository repository;

    @Override
    public void create(AbstractEvent event) {
        repository.save(event);
    }
}
