package org.banking.transaction.controller.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record TransactionRequestDto(@Email
                                    @NotBlank
                                    String sourceEmail,
                                    @NotBlank
                                    String sourceAccount,
                                    @NotBlank
                                    String targetAccount,
                                    @Positive
                                    BigDecimal amount,
                                    String description) {
}