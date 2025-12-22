package org.acme.panache.restclient;


import io.smallrye.mutiny.Uni;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import org.acme.panache.dto.CustomerDto;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(configKey = "customer-api")
@Path("/customer")
public interface CustomerClient {

  @GET
  @Path("email/{value}")
  Uni<CustomerDto> getCustomerByEmail(@PathParam("value") String email,
                                      @HeaderParam("Authorization") String tokenBearer);
}