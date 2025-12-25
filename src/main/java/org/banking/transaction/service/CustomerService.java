package org.banking.transaction.service;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.banking.transaction.dto.CustomerDto;
import org.banking.transaction.restclient.CustomerClient;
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
