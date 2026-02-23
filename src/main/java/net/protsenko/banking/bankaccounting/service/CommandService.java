package net.protsenko.banking.bankaccounting.service;

public interface CommandService<T> {
    void create(T command);
}
