package org.acme.panache.controller;

import io.quarkus.panache.common.Sort;
import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.panache.dto.TransferRequest;
import org.acme.panache.entity.Transaction;
import org.acme.panache.service.TransactionService;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.List;

@Path("/transactions")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TransactionResource {

  @Inject
  JsonWebToken jwt;

  @Inject
  TransactionService service;

  @GET
  @RolesAllowed("ROLE_ADMIN")
  public List<Transaction> get() {
    return Transaction.listAll(Sort.by("timestamp"));
  }

  @POST
  @Path("/transfer")
  @RolesAllowed("ROLE_USER") // Seguridad Sesión 3
  @Transactional
  public Uni<Response> transfer(@Valid TransferRequest request) {
    // Validación: cuentas no pueden ser iguales
    if (request.sourceAccount.equals(request.targetAccount)) {
      return Uni.createFrom().item(Response.status(400).entity("Cuentas idénticas").build());
    }

    return service.initiateTransfer(request)
        .map(tx -> Response.status(Response.Status.ACCEPTED).entity(tx).build());
  }
}