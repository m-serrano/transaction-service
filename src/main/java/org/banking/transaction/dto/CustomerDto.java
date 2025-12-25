package org.banking.transaction.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CustomerDto(Long id,
                          String name,
                          String document,
                          String email,
                          CustomerRole role,
                          CustomerStatus status) {
}
