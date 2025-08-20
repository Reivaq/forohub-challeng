package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "topicos", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"titulo", "mensaje"})
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Topico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String titulo;

    @NotBlank
    @Column(columnDefinition = "TEXT")
    private String mensaje;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    @NotBlank
    private String status = "ABIERTO";

    @NotBlank
    private String autor;

    @NotBlank
    private String curso;

    public static Object builder() {
        return null;
    }

    public Long getId() {
        return 0L;
    }

    public String getTitulo() {
        return "";
    }

    public LocalDateTime getFechaCreacion() {
        return null;
    }

    public String getStatus() {
        return "";
    }

    public String getMensaje() {
        return "";
    }

    public String getAutor() {
        return "";
    }

    public String getCurso() {
        return "";
    }

    public void setTitulo(@NotBlank String titulo) {

    }

    public void setMensaje(@NotBlank String mensaje) {
    }

    public void setAutor(@NotBlank String autor) {
    }

    public void setCurso(@NotBlank String curso) {
    }

    public void setStatus(@NotBlank String status) {

    }
}
