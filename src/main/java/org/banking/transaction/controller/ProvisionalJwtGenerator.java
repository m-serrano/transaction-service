package org.banking.transaction.controller;

import io.smallrye.jwt.build.Jwt;
import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.banking.transaction.dto.JwtRequest;
import org.banking.transaction.service.CustomerService;

import java.util.Set;

@Path("/security")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProvisionalJwtGenerator {

  private final String jwtIssuer = "https://mserrano.corp.com/auth";

  @Inject
  CustomerService customerService;

  /*@POST
  @Path("/token-role")
  @PermitAll
  public Uni<Response> tokenRole(@Valid JwtRequest request) {
    return  Uni.createFrom().item(Response.status(400).entity(
        Jwt.issuer(jwtIssuer)
            .upn(request.username)
            .groups(Set.of(request.role))
            .expiresIn(3600)
            .sign()
    ).build());
  }

  @POST
  @Path("/token")
  @PermitAll
  public Uni<Response> token(@Valid JwtSimpleRequest request) {
    return  Uni.createFrom().item(Response.status(400).entity(
        Jwt.issuer(jwtIssuer)
            .upn(request.username)
            .expiresIn(3600)
            .sign()
    ).build());
  }*/

  @POST
  @Path("/token")
  @PermitAll
  public Uni<Response> token(@Valid JwtRequest request) {
    return  Uni.createFrom().item(
        Jwt.issuer(jwtIssuer)
            .upn(request.email)
            .expiresIn(3600)
            .groups(Set.of("ROLE_USER"))
            .sign()
    ).flatMap(basicToken -> customerService.getCustomerByEmail(request.email, "Bearer " + basicToken)
        ).map(customerDto -> Response.status(200).entity(
        Jwt.issuer(jwtIssuer)
            .upn(customerDto.email)
            .groups(Set.of(customerDto.role.name()))
            .expiresIn(3600)
            .sign()
    ).build()).onFailure()
        .transform(throwable -> new WebApplicationException("Entity not found", Response.Status.NOT_FOUND));
  }
}
