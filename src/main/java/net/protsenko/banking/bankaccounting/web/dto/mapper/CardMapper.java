package net.protsenko.banking.bankaccounting.web.dto.mapper;

import net.protsenko.banking.bankaccounting.domain.model.Card;
import net.protsenko.banking.bankaccounting.web.dto.CardDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CardMapper extends Mappable<Card, CardDTO> {
}
