package com.bankapp.common.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record BalanceUpdateDTO(
        @NotNull(message = "Balance is required")
        @PositiveOrZero(message = "Balance cannot be negative")
        Double balance
) {
}
