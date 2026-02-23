package net.protsenko.banking.bankaccounting.web.dto.mapper;

import net.protsenko.banking.bankaccounting.domain.model.Transaction;
import net.protsenko.banking.bankaccounting.web.dto.TransactionDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TransactionMapper extends Mappable<Transaction, TransactionDTO> {
}
