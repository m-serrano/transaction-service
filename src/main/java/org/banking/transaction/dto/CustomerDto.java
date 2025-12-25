package org.banking.transaction.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true) // Ignora campos que no necesitemos
public class CustomerDto {

  public Long id;
  public String name;
  public String document;
  public String email;
  public CustomerRole role;
  public CustomerStatus status;

  // Constructor vacío requerido para la deserialización de JSON
  public CustomerDto() {}
}
