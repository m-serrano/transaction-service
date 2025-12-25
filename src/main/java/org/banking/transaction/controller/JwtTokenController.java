package org.banking.transaction.controller;

import io.smallrye.jwt.build.Jwt;
import io.smallrye.mutiny.Uni;
import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.banking.transaction.controller.dto.JwtTokenRequestDto;
import org.banking.transaction.controller.dto.JwtTokenResponseDto;
import org.banking.transaction.service.CustomerService;

import java.util.Set;

@Path("/security")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class JwtTokenController {
  private static final long EXPIRES_IN = 3600;
  private final String JWT_ISSUER = "https://mserrano.corp.com/auth";

  @Inject
  private CustomerService customerService;

  @POST
  @Path("/token")
  @PermitAll
  public Uni<Response> token(@Valid JwtTokenRequestDto request) {
    return  Uni.createFrom().item(
        Jwt.issuer(JWT_ISSUER)
            .upn(request.email())
            .expiresIn(60)
            .groups(Set.of("ROLE_USER"))
            .sign()
    ).flatMap(basicToken -> customerService.getCustomerByEmail(request.email(), "Bearer " + basicToken)
        ).map(customerDto -> Response.status(200).entity(
            new JwtTokenResponseDto(
                Jwt.issuer(JWT_ISSUER)
                    .upn(customerDto.email())
                    .groups(Set.of(customerDto.role().name()))
                    .expiresIn(EXPIRES_IN)
                    .sign(),
                "Bearer",
                EXPIRES_IN
            )
    ).build()).onFailure()
        .transform(throwable -> new WebApplicationException("Entity not found", Response.Status.NOT_FOUND));
  }
}
