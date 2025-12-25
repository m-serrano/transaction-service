package org.banking.transaction.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class TransferRequest {
  @Email
  @NotBlank
  public String sourceEmail;
  @NotBlank
  public String sourceAccount;
  @NotBlank
  public String targetAccount;
  @Positive
  public BigDecimal amount;
  public String description;
}
