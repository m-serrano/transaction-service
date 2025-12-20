package org.acme.panache.events;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import org.acme.panache.entity.Transaction;
import org.acme.panache.entity.TransactionStatus;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class TransactionResponseConsumer {

  @Incoming("transaction-result") // Escucha de Account Service
  @Transactional
  public void handleAccountResult(TransactionResultEvent result) {
    Transaction tx = Transaction.findById(result.transactionId);
    if (tx != null) {
      if (result.success) {
        tx.status = TransactionStatus.COMPLETED;
        // Aquí podrías disparar la métrica de éxito (Sesión 5)
      } else {
        tx.status = TransactionStatus.FAILED;
        // Aquí podrías disparar la métrica de fallo
      }
    }
  }
}