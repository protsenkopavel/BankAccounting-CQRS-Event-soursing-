package net.protsenko.banking.bankaccounting.service.card.impl;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.model.Card;
import net.protsenko.banking.bankaccounting.events.CardCreateEvent;
import net.protsenko.banking.bankaccounting.service.card.CardCommandService;
import net.protsenko.banking.bankaccounting.service.event.EventService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CardCommandServiceImpl implements CardCommandService {
    private final EventService eventService;

    @Override
    public void create(Card command) {
        CardCreateEvent cardCreateEvent = new CardCreateEvent(command);
        eventService.create(cardCreateEvent);
    }
}
