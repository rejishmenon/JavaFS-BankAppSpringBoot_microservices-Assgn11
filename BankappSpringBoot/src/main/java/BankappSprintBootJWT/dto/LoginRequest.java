package BankappSprintBootJWT.dto;

import jakarta.validation.constraints.NotNull;

public record LoginRequest(
        @NotNull(message = "Account id is required")
        Integer accountId,

        @NotNull(message = "PIN is required")
        Integer pin
) {
}
