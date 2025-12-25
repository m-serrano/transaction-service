package org.banking.transaction.controller.dto;

import org.banking.transaction.entity.TransactionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionResponseDto(String transactionId,
                                     String sourceEmail,
                                     String sourceAccountNumber,
                                     String targetAccountNumber,
                                     BigDecimal amount,
                                     LocalDateTime timestamp,
                                     TransactionStatus status,
                                     String description) {
}
