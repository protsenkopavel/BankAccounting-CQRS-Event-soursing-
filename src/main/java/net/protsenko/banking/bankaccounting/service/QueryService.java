package net.protsenko.banking.bankaccounting.service;

import java.util.UUID;

public interface QueryService<T> {
    T getById(UUID id);
}
