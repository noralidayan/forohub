package com.alurachallenge.Forohub.domain.usuario;

import jakarta.validation.constraints.NotNull;

public record ActualizacionUsuarioDTO(
        @NotNull Long id,
        String name,
        String email,
        String username,
        String password
) {
}
