package org.banking.transaction.controller.dto;

public record JwtTokenResponseDto(String AccessToken, String tokenType, long expiresIn) {
}
