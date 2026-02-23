package net.protsenko.banking.bankaccounting.web.dto.mapper;

import net.protsenko.banking.bankaccounting.domain.model.Client;
import net.protsenko.banking.bankaccounting.web.dto.ClientDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapper extends Mappable<Client, ClientDTO> {
}
