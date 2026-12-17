package com.example.bank.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;

public record BankRequest(
        @NotBlank String name,
        @NotBlank @Email String email
) {}