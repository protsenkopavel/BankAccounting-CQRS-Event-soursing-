package net.protsenko.banking.bankaccounting.web.dto.mapper;

import net.protsenko.banking.bankaccounting.domain.model.Account;
import net.protsenko.banking.bankaccounting.web.dto.AccountDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AccountMapper extends Mappable<Account, AccountDTO> {
}
