package net.protsenko.banking.bankaccounting.service.account.impl;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.model.Account;
import net.protsenko.banking.bankaccounting.events.AccountCreateEvent;
import net.protsenko.banking.bankaccounting.service.account.AccountCommandService;
import net.protsenko.banking.bankaccounting.service.event.EventService;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountCommandServiceImpl implements AccountCommandService {
    private final EventService eventService;

    @Override
    public void create(Account command) {
        AccountCreateEvent accountCreateEvent = new AccountCreateEvent(command);
        eventService.create(accountCreateEvent);
    }
}
