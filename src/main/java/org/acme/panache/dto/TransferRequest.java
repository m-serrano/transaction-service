package org.acme.panache.dto;

import java.math.BigDecimal;

public class TransferRequest {
  public String sourceAccount;
  public String targetAccount;
  public BigDecimal amount;
  public String description;
}
