package net.protsenko.banking.bankaccounting.web.security.service;

import net.protsenko.banking.bankaccounting.domain.model.Card;
import net.protsenko.banking.bankaccounting.domain.model.Transaction;
import net.protsenko.banking.bankaccounting.web.security.SecurityUser;

import java.util.UUID;

public interface SecurityService {
    SecurityUser getUserFromRequest();

    boolean canAccessClient(UUID clientId);

    boolean canAccessCard(UUID cardId);

    boolean canAccessCard(Card card);

    boolean canAccessTransaction(UUID transactionId);
}
