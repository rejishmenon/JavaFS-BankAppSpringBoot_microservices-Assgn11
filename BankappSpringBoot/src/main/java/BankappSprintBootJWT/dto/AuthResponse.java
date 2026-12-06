package BankappSprintBootJWT.dto;

public record AuthResponse(
        String token,
        int accountId,
        String name
) {
}
