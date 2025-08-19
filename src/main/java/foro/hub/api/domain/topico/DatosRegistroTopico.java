package foro.hub.api.domain.topico;

import jakarta.validation.constraints.NotNull;

public record DatosRegistroTopico(
        @NotNull Long autorId,
        @NotNull Long cursoId,
        @NotNull String titulo,
        @NotNull String mensaje
) {
}
