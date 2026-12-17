package com.example.bank.dto;

import jakarta.validation.constraints.NotBlank;

public record AccountRequest(
        @NotBlank String accountType
) {}