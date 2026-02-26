package net.protsenko.banking.bankaccounting.web.security.service.impl;

import lombok.RequiredArgsConstructor;
import net.protsenko.banking.bankaccounting.domain.exception.ResourceNotFoundException;
import net.protsenko.banking.bankaccounting.domain.model.Card;
import net.protsenko.banking.bankaccounting.domain.model.Client;
import net.protsenko.banking.bankaccounting.domain.model.Transaction;
import net.protsenko.banking.bankaccounting.service.card.CardService;
import net.protsenko.banking.bankaccounting.service.client.ClientService;
import net.protsenko.banking.bankaccounting.service.transaction.TransactionService;
import net.protsenko.banking.bankaccounting.web.security.SecurityUser;
import net.protsenko.banking.bankaccounting.web.security.service.SecurityService;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service("ssi")
@RequiredArgsConstructor
public class SecurityServiceImpl implements SecurityService {
    private final ClientService clientService;
    private final CardService cardService;
    private final TransactionService transactionService;

    @Override
    public SecurityUser getUserFromRequest() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (!authentication.isAuthenticated()) {
            return null;
        }

        if (authentication.getPrincipal().equals("anonymousUser")) {
            return null;
        }

        return (SecurityUser) authentication.getPrincipal();
    }

    @Override
    public boolean canAccessClient(UUID clientId) {
        SecurityUser securityUser = getUserFromRequest();
        UUID id = securityUser.getId();
        return clientId.equals(id);
    }

    @Override
    public boolean canAccessCard(UUID cardId) {
        SecurityUser securityUser = getUserFromRequest();
        UUID id = securityUser.getId();
        Client client = clientService.getById(id);
        return client.getCards()
                .stream().anyMatch(c -> c.getId().equals(cardId));
    }

    @Override
    public boolean canAccessCard(Card card) {
        try {
            Card foundCard = cardService.getByNumberAndDateAndCvv(
                    card.getNumber(),
                    card.getDate(),
                    card.getCvv()
            );
            return canAccessCard(foundCard.getId());
        } catch (ResourceNotFoundException e) {
            return false;
        }
    }

    @Override
    public boolean canAccessTransaction(UUID transactionId) {
        SecurityUser securityUser = getUserFromRequest();
        UUID id = securityUser.getId();
        Client client = clientService.getById(id);
        Transaction transaction = transactionService.getById(transactionId);
        return client.getCards().contains(transaction.getCardFrom())
                || client.getCards().contains(transaction.getCardTo());
    }
}
