package com.example.demo.controller;

import com.example.demo.dto.TopicoRequest;
import com.example.demo.dto.TopicoResponse;
import com.example.demo.mapper.TopicoMapper;
import com.example.demo.model.Topico;
import com.example.demo.repository.TopicoRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoRepository repository;

    public TopicoController(TopicoRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @Transactional
    public ResponseEntity<TopicoResponse> crearTopico(@RequestBody @Valid TopicoRequest req) {
        if (repository.findByTituloAndMensaje(req.titulo(), req.mensaje()).isPresent())
            return ResponseEntity.badRequest().build();
        Topico guardado = repository.save(TopicoMapper.toEntity(req));
        return ResponseEntity.status(201).body(TopicoMapper.toResponse(guardado));
    }

    @GetMapping
    public Page<TopicoResponse> listar(
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Integer anio,
            @PageableDefault(size = 10, sort = "fechaCreacion") Pageable pageable
    ) {
        return repository.search(curso, anio, pageable).map(TopicoMapper::toResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponse> detalle(@PathVariable Long id) {
        return repository.findById(id)
                .map(t -> ResponseEntity.ok(TopicoMapper.toResponse(t)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @Transactional
    public ResponseEntity<TopicoResponse> actualizar(@PathVariable Long id, @RequestBody @Valid TopicoRequest req) {
        return repository.findById(id).map(t -> {
            repository.findByTituloAndMensaje(req.titulo(), req.mensaje())
                    .filter(dup -> !dup.getId().equals(id))
                    .ifPresent(dup -> { throw new IllegalArgumentException("Tópico duplicado"); });

            t.setTitulo(req.titulo());
            t.setMensaje(req.mensaje());
            t.setAutor(req.autor());
            t.setCurso(req.curso());
            t.setStatus(req.status());
            Topico actualizado = repository.save(t);
            return ResponseEntity.ok(TopicoMapper.toResponse(actualizado));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<Object> eliminar(@PathVariable Long id) {
        return repository.findById(id).map(t -> {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        }).orElse(ResponseEntity.notFound().build());
    }
}
