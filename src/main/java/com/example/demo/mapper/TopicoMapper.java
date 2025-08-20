package com.example.demo.mapper;

import com.example.demo.dto.TopicoRequest;
import com.example.demo.dto.TopicoResponse;
import com.example.demo.model.Topico;

import static com.example.demo.model.Topico.*;

public class TopicoMapper {
    public static Topico toEntity(TopicoRequest r) {
        assert builder() != null;
        if (builder() != null) {
            return builder()
                    .titulo(r.titulo())
                    .mensaje(r.mensaje())
                    .autor(r.autor())
                    .curso(r.curso())
                    .status(r.status())
                    .build();
        }
    }
    public static TopicoResponse toResponse(Topico t) {
        return new TopicoResponse(
                t.getId(), t.getTitulo(), t.getMensaje(),
                t.getFechaCreacion(), t.getStatus(), t.getAutor(), t.getCurso()
        );
    }
}
