package foro.hub.api.domain.topico;

import jakarta.validation.constraints.NotNull;

public record DatosAgregarRespuesta(
        @NotNull Long autorId,
        @NotNull String mensaje,
        @NotNull String solucion
) {
}
