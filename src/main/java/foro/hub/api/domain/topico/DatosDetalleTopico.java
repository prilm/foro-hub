package foro.hub.api.domain.topico;

import java.time.LocalDateTime;
import java.util.List;

public record DatosDetalleTopico(
        Long id,
        String autor,
        Curso curso,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        List<DatosDetalleRespuesta> respuestas
) {
    public DatosDetalleTopico(Topico topico) {
        this(
            topico.getId(),
            topico.getAutor().getNombre(),
            topico.getCurso(),
            topico.getTitulo(),
            topico.getMensaje(),
            topico.getFechaCreacion(),
            topico.getRespuestas().stream().map(DatosDetalleRespuesta::new).toList()
        );
    }
}
