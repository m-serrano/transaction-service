package org.banking.transaction.dto;

import jakarta.validation.constraints.Email;

public class JwtRequest {
  @Email
  public String email;
  //@Pattern(regexp="ROLE_ADMIN|ROLE_USER")
  //public String role;
}
