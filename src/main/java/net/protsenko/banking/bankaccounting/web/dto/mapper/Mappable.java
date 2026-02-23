package net.protsenko.banking.bankaccounting.web.dto.mapper;

import java.util.List;

public interface Mappable<E, D> {
    E fromDTO(D dto);
    D toDTO(E entity);

    List<D> toDTO(List<E> entities);
}
