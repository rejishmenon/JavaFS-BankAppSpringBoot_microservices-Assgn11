package com.bankapp.common.dto;

public record AccountDTO(
        Integer id,
        String name,
        Double balance,
        Integer pin
) {
}
