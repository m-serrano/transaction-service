package org.banking.transaction.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import org.hibernate.annotations.GenericGenerator;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction extends PanacheEntityBase {
  @Id
  @GeneratedValue(generator = "UUID")
  @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
  public String transactionId; // ID único requerido por RF3

  public String sourceEmail;
  public String sourceAccountNumber;
  public String targetAccountNumber;

  @DecimalMin(value = "0.01", message = "El monto debe ser mayor a cero")
  public BigDecimal amount;

  public LocalDateTime timestamp;

  @Enumerated(EnumType.STRING)
  public TransactionStatus status; // PENDING, COMPLETED, FAILED

  public String description;

  public Transaction() {
    this.timestamp = LocalDateTime.now();
  }
}
