package net.protsenko.banking.bankaccounting.service.card;

import net.protsenko.banking.bankaccounting.domain.model.Card;
import net.protsenko.banking.bankaccounting.service.CommandService;
import net.protsenko.banking.bankaccounting.service.QueryService;

public interface CardService extends QueryService<Card>, CommandService<Card> {
}
