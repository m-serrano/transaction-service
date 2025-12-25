package org.banking.transaction;

import io.quarkus.test.junit.QuarkusTest;
import io.smallrye.jwt.build.Jwt;
import org.junit.jupiter.api.Test;

import java.util.Set;

@QuarkusTest
public class TestJwt {
  @Test
  public void testCustomerEntity() {
    String token = Jwt.issuer("https://mserrano.corp.com/auth")
        .upn("user1@email.com")
        .expiresIn(3600)
        .groups(Set.of("ROLE_USER"))
        .sign();
    System.out.println(token);
  }
}
