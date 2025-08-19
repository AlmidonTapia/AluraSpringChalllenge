package com.atapia.AluraSpringChalllenge.controller;

import com.atapia.AluraSpringChalllenge.dto.*;
import com.atapia.AluraSpringChalllenge.entity.Curso;
import com.atapia.AluraSpringChalllenge.entity.Topico;
import com.atapia.AluraSpringChalllenge.entity.Usuario;
import com.atapia.AluraSpringChalllenge.repository.CursoRepository;
import com.atapia.AluraSpringChalllenge.repository.TopicoRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/topicos")
@SecurityRequirement(name = "bearer-key")
@Tag(name = "Tópicos", description = "Operaciones CRUD para tópicos del foro")
public class TopicoController {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @PostMapping
    @Transactional
    public ResponseEntity<DatosDetalleTopico> registrarTopico(
            @RequestBody @Valid DatosRegistroTopico datosRegistroTopico,
            UriComponentsBuilder uriComponentsBuilder,
            Authentication authentication) {

        // Verificar que no existe un tópico duplicado
        if (topicoRepository.existsByTituloAndMensaje(datosRegistroTopico.titulo(), datosRegistroTopico.mensaje())) {
            return ResponseEntity.badRequest().build();
        }

        Usuario autor = (Usuario) authentication.getPrincipal();
        Curso curso = cursoRepository.getReferenceById(datosRegistroTopico.cursoId());

        Topico topico = new Topico(datosRegistroTopico.titulo(), datosRegistroTopico.mensaje(), autor, curso);
        topicoRepository.save(topico);

        DatosDetalleTopico datosDetalle = new DatosDetalleTopico(topico);
        URI url = uriComponentsBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();

        return ResponseEntity.created(url).body(datosDetalle);
    }

    @GetMapping
    public ResponseEntity<Page<DatosListadoTopico>> listarTopicos(
            @PageableDefault(size = 10, sort = { "fechaCreacion" }) Pageable paginacion,
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Integer ano) {

        Page<Topico> topicos;

        if (curso != null && ano != null) {
            topicos = topicoRepository.findByCursoAndAno(curso, ano, paginacion);
        } else {
            topicos = topicoRepository.findAll(paginacion);
        }

        return ResponseEntity.ok(topicos.map(DatosListadoTopico::new));
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosDetalleTopico> retornarDatosTopico(@PathVariable Long id) {
        Topico topico = topicoRepository.getReferenceById(id);
        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<DatosDetalleTopico> actualizarTopico(
            @PathVariable Long id,
            @RequestBody @Valid DatosActualizarTopico datosActualizarTopico,
            Authentication authentication) {

        Topico topico = topicoRepository.getReferenceById(id);
        Usuario usuarioActual = (Usuario) authentication.getPrincipal();

        // Verificar que el usuario es el autor del tópico
        if (!topico.getAutor().getId().equals(usuarioActual.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        topico.actualizarDatos(datosActualizarTopico.titulo(), datosActualizarTopico.mensaje());
        return ResponseEntity.ok(new DatosDetalleTopico(topico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<?> eliminarTopico(@PathVariable Long id, Authentication authentication) {
        Topico topico = topicoRepository.getReferenceById(id);
        Usuario usuarioActual = (Usuario) authentication.getPrincipal();

        // Verificar que el usuario es el autor del tópico
        if (!topico.getAutor().getId().equals(usuarioActual.getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        topicoRepository.delete(topico);
        return ResponseEntity.noContent().build();
    }
}
