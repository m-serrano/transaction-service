package org.banking.transaction.events;

import io.micrometer.core.instrument.MeterRegistry;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.banking.transaction.entity.Transaction;
import org.banking.transaction.entity.TransactionStatus;
import org.eclipse.microprofile.reactive.messaging.Incoming;

import java.math.BigDecimal;

@ApplicationScoped
public class TransactionResponseConsumer {
  @Inject
  MeterRegistry registry;

  @Incoming("transaction-result") // Escucha de Account Service
  @Transactional
  public void handleAccountResult(TransactionResultEvent result) {
    Transaction tx = Transaction.findById(result.transactionId);
    if (tx != null) {
      if (result.success) {
        tx.status = TransactionStatus.COMPLETED;
        this.recordSucceedTransaction(tx.amount);
      } else {
        tx.status = TransactionStatus.FAILED;
        this.recordFailedTransaction(tx.amount);
      }
    }
  }

  public void recordSucceedTransaction(BigDecimal amount) {
    registry.counter("transactions.success.total").increment();
    registry.gauge("transactions.amount.total", amount);
  }

  public void recordFailedTransaction(BigDecimal amount) {
    registry.counter("transactions.failed.total").increment();
    registry.gauge("transactions.amount.total", amount);
  }
}