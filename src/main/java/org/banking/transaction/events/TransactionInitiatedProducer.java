package org.banking.transaction.events;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.banking.transaction.controller.dto.TransactionRequestDto;
import org.banking.transaction.entity.Transaction;
import org.banking.transaction.entity.TransactionStatus;
import org.banking.transaction.dto.TransactionInitiatedEventDto;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;

@ApplicationScoped
public class TransactionInitiatedProducer {

  @Inject
  @Channel("transaction-initiated")
  Emitter<TransactionInitiatedEventDto> eventEmitter;

  @Transactional
  public Uni<Transaction> initiateTransaction(TransactionRequestDto request) {
    Transaction tx = new Transaction();
    tx.sourceEmail = request.sourceEmail();
    tx.sourceAccountNumber = request.sourceAccount();
    tx.targetAccountNumber = request.targetAccount();
    tx.amount = request.amount();
    tx.status = TransactionStatus.PENDING;
    tx.description = request.description();
    tx.persist();

    TransactionInitiatedEventDto event =
        new TransactionInitiatedEventDto(
            tx.transactionId,
            tx.sourceEmail,
            tx.sourceAccountNumber,
            tx.targetAccountNumber, tx.amount);
    eventEmitter.send(event);

    return Uni.createFrom().item(tx);
  }
}