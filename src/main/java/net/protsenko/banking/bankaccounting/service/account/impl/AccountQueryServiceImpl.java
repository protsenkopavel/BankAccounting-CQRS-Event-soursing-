package net.protsenko.banking.bankaccounting.service.account.impl;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.exception.ResourceNotFoundException;
import net.protsenko.banking.bankaccounting.domain.model.Account;
import net.protsenko.banking.bankaccounting.repository.AccountRepository;
import net.protsenko.banking.bankaccounting.service.account.AccountQueryService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccountQueryServiceImpl implements AccountQueryService {
    private final AccountRepository accountRepository;

    @Override
    public Account getById(UUID id) {
        return accountRepository.findById(id)
                .orElseThrow(ResourceNotFoundException::new);
    }
}
