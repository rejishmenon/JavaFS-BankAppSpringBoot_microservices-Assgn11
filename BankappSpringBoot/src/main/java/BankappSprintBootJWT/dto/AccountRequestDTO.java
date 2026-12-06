package BankappSprintBootJWT.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record AccountRequestDTO(
        @NotBlank(message = "Account name is required")
        @Size(max = 100, message = "Account name must be at most 100 characters")
        String name,

        @NotNull(message = "Initial balance is required")
        @PositiveOrZero(message = "Initial balance cannot be negative")
        Double balance,

        @NotNull(message = "PIN is required")
        @Min(value = 1000, message = "PIN must be at least 4 digits")
        @Max(value = 9999, message = "PIN must be at most 4 digits")
        Integer pin
) {
}
