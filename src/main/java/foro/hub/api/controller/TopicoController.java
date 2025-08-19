package foro.hub.api.controller;

import foro.hub.api.domain.topico.*;
import jakarta.validation.Valid;
import foro.hub.api.domain.usuario.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/topicos")
public class TopicoController {
    @Autowired
    private TopicoRepository topicoRepository;
    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private CursoRepository cursoRepository;
    @Autowired
    private RespuestaRepository respuestaRepository;

    @Transactional
    @PostMapping
    public ResponseEntity registrar(@RequestBody @Valid DatosRegistroTopico datos, UriComponentsBuilder uriComponentsBuilder) {
        var autor = usuarioRepository.findById(datos.autorId()).get();
        var curso = cursoRepository.findById(datos.cursoId()).get();
        var topico = new Topico(curso, autor, datos.titulo(), datos.mensaje());
        var topicoEncontrado = topicoRepository.findByTituloAndMensaje(topico.getTitulo(), topico.getMensaje());
        if (topicoEncontrado.isPresent()) {
            return ResponseEntity.badRequest().body("Tópico duplicado (título y mensaje)");
        }
        topicoRepository.save(topico);
        var uri = uriComponentsBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();

        return ResponseEntity.created(uri).body(new DatosDetalleTopico(topico));
    }

    @GetMapping
    public ResponseEntity<Page<DatosListaTopico>> listar(@PageableDefault(size = 10, sort = {"fechaCreacion"}) Pageable paginacion) {
        var resultados = topicoRepository.findAll(paginacion);
        var page = resultados.map(DatosListaTopico::new);

        return ResponseEntity.ok(page);
    }

    @Transactional
    @PutMapping("/{id}")
    public ResponseEntity actualizar(@PathVariable Long id, @RequestBody @Valid DatosActualizacionTopico datos) {
        var topico = topicoRepository.getReferenceById(id);
        topico.actualizar(datos);

        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    @Transactional
    @DeleteMapping("/{id}")
    public ResponseEntity eliminar(@PathVariable Long id) {
        if (topicoRepository.existsById(id)) {
            topicoRepository.deleteById(id);
        } else {
            System.out.println("No existe el tópico con ID: " + id);
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity detallar(@PathVariable Long id) {
        var topico = topicoRepository.getReferenceById(id);

        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    @Transactional
    @PostMapping("/{id}/respuestas")
    public ResponseEntity agregarRespuesta(@PathVariable Long id, @RequestBody @Valid DatosAgregarRespuesta datos, UriComponentsBuilder uriComponentsBuilder) {
        var topico = topicoRepository.findById(id).get();
        var autor = usuarioRepository.findById(datos.autorId()).get();
        var respuesta = new Respuesta(topico, autor, datos.mensaje(), datos.solucion());
        respuestaRepository.save(respuesta);

        var uri = uriComponentsBuilder.path("/topicos/{id}").buildAndExpand(id).toUri();

        return ResponseEntity.created(uri).body(new DatosDetalleTopico(topico));
    }
}
