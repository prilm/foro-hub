package foro.hub.api.domain.topico;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import foro.hub.api.domain.usuario.Usuario;

import java.time.LocalDateTime;


@Table(name = "respuestas")
@Entity(name = "Respuesta")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Respuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "topico_id")
    private Topico topico;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id")
    private Usuario autor;

    @Column(unique = true)
    private String mensaje;

    private LocalDateTime fechaCreacion;

    private String solucion;

    public Respuesta(Topico topico, Usuario autor, String mensaje, String solucion) {
        this.topico = topico;
        this.autor = autor;
        this.mensaje = mensaje;
        this.solucion = solucion;
        this.fechaCreacion = LocalDateTime.now();
    }
}
