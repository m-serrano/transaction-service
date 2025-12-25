package org.banking.transaction.dto;

public record TransactionResultEventDto(String transactionId,
                                        boolean success) {
}
