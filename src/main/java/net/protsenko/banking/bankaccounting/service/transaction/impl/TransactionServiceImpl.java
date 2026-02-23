package net.protsenko.banking.bankaccounting.service.transaction.impl;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.model.Transaction;
import net.protsenko.banking.bankaccounting.service.transaction.TransactionCommandService;
import net.protsenko.banking.bankaccounting.service.transaction.TransactionQueryService;
import net.protsenko.banking.bankaccounting.service.transaction.TransactionService;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TransactionServiceImpl implements TransactionService {
    private final TransactionCommandService transactionCommandService;
    private final TransactionQueryService transactionQueryService;

    @Override
    public void create(Transaction command) {
        transactionCommandService.create(command);
    }

    @Override
    public Transaction getById(UUID id) {
        return transactionQueryService.getById(id);
    }
}
