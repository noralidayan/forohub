package com.alurachallenge.Forohub.domain.topico;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record TopicoDTO(
        @NotNull(message = "El título no se puede repetir.")
        String title,
        @NotNull(message = "Utilice un lenguaje apropiado en el mensaje que no supere los 700 caracteres de longitud.")
        String message,
        @NotNull(message = "Seleccione uno de los Estados ´ACTIVO´ o ´INACTIVO´")
        Status status,
        @NotNull(message = "Utilice su ID de autor de usuario_Id")
        Long usuario_Id,
        @NotNull(message = "Recuerda utilizar el curso apropiado para tu publicación.")
        String curso,
        LocalDateTime date
) {
        @Override
        public String title() {
                return title;
        }

        @Override
        public String message() {
                return message;
        }

        @Override
        public Status status() {
                return status;
        }

        @Override
        public Long usuario_Id() {
                return usuario_Id;
        }

        @Override
        public String curso() {
                return curso;
        }

        @Override
        public LocalDateTime date() {
                return date;
        }
}