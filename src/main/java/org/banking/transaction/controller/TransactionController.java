package org.banking.transaction.controller;

import io.quarkus.panache.common.Sort;
import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.banking.transaction.controller.dto.TransactionResponseDto;
import org.banking.transaction.controller.dto.TransactionRequestDto;
import org.banking.transaction.entity.Transaction;
import org.banking.transaction.events.TransactionInitiatedProducer;
import org.eclipse.microprofile.jwt.JsonWebToken;
import org.jboss.logging.Logger;

import java.util.List;

@Path("/transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionController {

  private static final Logger Log = Logger.getLogger(TransactionController.class);

  @Inject
  JsonWebToken jwt;

  @Inject
  private TransactionInitiatedProducer service;

  @GET
  @RolesAllowed("ROLE_USER")
  public List<Transaction> get() {
    Log.info("TransactionController.get - start");
    return Transaction.listAll(Sort.by("timestamp"));
  }

  @POST
  @Path("/transfer")
  @RolesAllowed({"ROLE_USER", "ROLE_ADMIN"}) // Seguridad Sesión 3
  @Transactional
  public Uni<Response> transfer(@Valid TransactionRequestDto request) {
    Log.info("TransactionController.transfer - start");
    if (request.sourceAccount().equals(request.targetAccount())) {
      return Uni.createFrom().item(Response.status(400).entity("Cuentas idénticas").build());
    }
    return service.initiateTransaction(request)
        .map(tx ->
            Response.status(Response.Status.ACCEPTED)
                .entity(
                    new TransactionResponseDto(
                        tx.transactionId,
                        tx.sourceEmail,
                        tx.sourceAccountNumber,
                        tx.targetAccountNumber,
                        tx.amount,
                        tx.timestamp,
                        tx.status,
                        tx.description)
                )
                .build()
        );
  }
}