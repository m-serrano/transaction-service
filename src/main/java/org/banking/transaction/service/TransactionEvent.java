package org.banking.transaction.service;

import java.math.BigDecimal;

public class TransactionEvent {
  public String transactionId; // ID único requerido por RF3
  public String sourceEmail;
  public String sourceAccountNumber;
  public String targetAccountNumber;
  public BigDecimal amount;

  public TransactionEvent(String transactionId, String sourceEmail, String sourceAccountNumber, String targetAccountNumber, BigDecimal amount) {
    this.transactionId = transactionId;
    this.sourceEmail = sourceEmail;
    this.sourceAccountNumber = sourceAccountNumber;
    this.targetAccountNumber = targetAccountNumber;
    this.amount = amount;
  }
}
