package org.banking.transaction.controller.dto;

import jakarta.validation.constraints.Email;

public record JwtTokenRequestDto(@Email String email) {
}
