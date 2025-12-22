package org.acme.panache.service;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.panache.dto.CustomerDto;
import org.acme.panache.restclient.CustomerClient;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@ApplicationScoped
public class CustomerService {

  @Inject
  @RestClient
  CustomerClient customerClient;

  public Uni<CustomerDto> getCustomerByEmail(String email, String tokenBearer) {
    return customerClient.getCustomerByEmail(email, tokenBearer);
  }
}
