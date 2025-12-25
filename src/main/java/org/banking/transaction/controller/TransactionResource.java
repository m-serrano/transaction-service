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
import org.banking.transaction.dto.TransferRequest;
import org.banking.transaction.entity.Transaction;
import org.banking.transaction.service.TransactionService;
import org.eclipse.microprofile.jwt.JsonWebToken;
import org.jboss.logging.Logger;

import java.util.List;

@Path("/transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionResource {

  private static final Logger Log = Logger.getLogger(TransactionResource.class);

  @Inject
  JsonWebToken jwt;

  @Inject
  TransactionService service;

  @GET
  @RolesAllowed("ROLE_ADMIN")
  public List<Transaction> get() {
    Log.info("TransactionResource.get - start");
    return Transaction.listAll(Sort.by("timestamp"));
  }

  @POST
  @Path("/transfer")
  @RolesAllowed("ROLE_USER") // Seguridad Sesión 3
  @Transactional
  public Uni<Response> transfer(@Valid TransferRequest request) {
    Log.info("TransactionResource.transfer - start");
    // Validación: cuentas no pueden ser iguales
    if (request.sourceAccount.equals(request.targetAccount)) {
      return Uni.createFrom().item(Response.status(400).entity("Cuentas idénticas").build());
    }

    return service.initiateTransfer(request)
        .map(tx -> Response.status(Response.Status.ACCEPTED).entity(tx).build());
  }
}