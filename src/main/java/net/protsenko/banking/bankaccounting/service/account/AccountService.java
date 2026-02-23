package net.protsenko.banking.bankaccounting.service.account;

import net.protsenko.banking.bankaccounting.domain.model.Account;
import net.protsenko.banking.bankaccounting.service.CommandService;
import net.protsenko.banking.bankaccounting.service.QueryService;

public interface AccountService extends QueryService<Account>, CommandService<Account> {

}
