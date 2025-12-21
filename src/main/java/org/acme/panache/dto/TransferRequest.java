package org.acme.panache.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public class TransferRequest {
  @NotBlank
  public String sourceAccount;
  @NotBlank
  public String targetAccount;
  @Positive
  public BigDecimal amount;
  public String description;
}
