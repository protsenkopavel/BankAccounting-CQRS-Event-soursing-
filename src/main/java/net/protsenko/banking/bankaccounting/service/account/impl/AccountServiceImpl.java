package net.protsenko.banking.bankaccounting.service.account.impl;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.model.Account;
import net.protsenko.banking.bankaccounting.service.account.AccountCommandService;
import net.protsenko.banking.bankaccounting.service.account.AccountQueryService;
import net.protsenko.banking.bankaccounting.service.account.AccountService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {
    private final AccountQueryService queryService;
    private final AccountCommandService commandService;

    @Override
    public void create(Account command) {
        commandService.create(command);
    }

    @Override
    public Account getById(UUID id) {
        return queryService.getById(id);
    }
}
