package org.acme.panache.service;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.acme.panache.dto.TransferRequest;
import org.acme.panache.entity.Transaction;
import org.acme.panache.entity.TransactionStatus;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

@ApplicationScoped
public class TransactionService {

  @Inject
  @Channel("transaction-initiated")
  Emitter<TransactionEvent> eventEmitter;

  @Transactional
  public Uni<Transaction> initiateTransfer(TransferRequest request) {
    Transaction tx = new Transaction();
    tx.sourceAccountNumber = request.sourceAccount;
    tx.targetAccountNumber = request.targetAccount;
    tx.amount = request.amount;
    tx.status = TransactionStatus.PENDING;
    tx.description = request.description;
    tx.persist(); // Guardamos en la BD local de transacciones

    // Publicamos evento a Kafka para Account Service
    TransactionEvent event = new TransactionEvent(tx.transactionId, tx.sourceAccountNumber,
        tx.targetAccountNumber, tx.amount);
    eventEmitter.send(event);

    return Uni.createFrom().item(tx);
  }
}