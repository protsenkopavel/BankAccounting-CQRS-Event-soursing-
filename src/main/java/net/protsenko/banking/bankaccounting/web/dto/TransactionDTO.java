package net.protsenko.banking.bankaccounting.web.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Setter
public class TransactionDTO {
    @NotNull(
            message = "Id must be not null",
            groups = OnUpdate.class
    )
    @Null(
            message = "Id must be null",
            groups = OnCreate.class
    )
    private UUID id;

    @NotNull(
            message = "Sender card must be not null",
            groups = OnCreate.class
    )
    @Null(
            message = "Sender card must be null"
    )
    @Valid
    private CardDTO from;

    @NotNull(
            message = "Sender card must be not null",
            groups = OnCreate.class
    )
    @Null(
            message = "Sender card must be null"
    )
    @Valid
    private CardDTO to;

    @NotNull(
            message = "Amount must be not null",
            groups = OnCreate.class
    )
    @Positive(
            message = "Amount must be positive."
    )
    private BigDecimal amount;
}
