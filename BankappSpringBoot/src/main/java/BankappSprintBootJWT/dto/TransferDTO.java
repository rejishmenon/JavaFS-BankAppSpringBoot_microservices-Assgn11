package BankappSprintBootJWT.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TransferDTO(
        @NotNull(message = "Target account id is required")
        @Positive(message = "Target account id must be positive")
        Integer toAccountId,

        @NotNull(message = "Amount is required")
        @Positive(message = "Amount must be greater than zero")
        Double amount
) {
}
