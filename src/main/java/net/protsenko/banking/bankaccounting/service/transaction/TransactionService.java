package net.protsenko.banking.bankaccounting.service.transaction;

import net.protsenko.banking.bankaccounting.domain.model.Transaction;
import net.protsenko.banking.bankaccounting.service.CommandService;
import net.protsenko.banking.bankaccounting.service.QueryService;

public interface TransactionService extends QueryService<Transaction>, CommandService<Transaction> {
}
