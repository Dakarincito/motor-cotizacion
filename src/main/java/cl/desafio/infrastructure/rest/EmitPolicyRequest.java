package cl.desafio.infrastructure.rest;

import jakarta.validation.constraints.NotBlank;

/** JSON de entrada de POST /policies: la cotización a emitir. */
public record EmitPolicyRequest(@NotBlank String quoteId) {
}