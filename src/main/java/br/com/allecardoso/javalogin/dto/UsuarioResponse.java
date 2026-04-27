package br.com.allecardoso.javalogin.dto;

import java.time.OffsetDateTime;
import java.util.UUID;

public record UsuarioResponse(
        UUID id,
        String username,
        String email,
        String nome,
        OffsetDateTime createdAt,
        OffsetDateTime updatedAt
) {}
