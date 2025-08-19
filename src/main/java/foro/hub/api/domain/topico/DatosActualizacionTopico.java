package foro.hub.api.domain.topico;

import jakarta.validation.constraints.NotNull;

public record DatosActualizacionTopico(
    @NotNull String titulo,
    @NotNull String mensaje,
    @NotNull StatusTopico status){
}
