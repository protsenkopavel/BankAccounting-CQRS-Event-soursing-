package net.protsenko.banking.bankaccounting.service.transaction.impl;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.model.Transaction;
import net.protsenko.banking.bankaccounting.events.TransactionCreateEvent;
import net.protsenko.banking.bankaccounting.service.event.EventService;
import net.protsenko.banking.bankaccounting.service.transaction.TransactionCommandService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TransactionCommandServiceImpl implements TransactionCommandService {
    private final EventService eventService;

    @Override
    public void create(Transaction command) {
        TransactionCreateEvent transactionCreateEvent = new TransactionCreateEvent(command);
        eventService.create(transactionCreateEvent);
    }
}
