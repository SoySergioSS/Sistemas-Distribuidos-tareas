package com.grupo8.tareas.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "enlaces")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Enlace {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "La URL es obligatoria")
    @Column(nullable = false, length = 1000)
    private String url;

    @Column(length = 200)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoEnlace tipo = TipoEnlace.OTRO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tarea_id", nullable = false)
    @JsonIgnore
    private Tarea tarea;

    public enum TipoEnlace {
        GITHUB("GitHub"),
        DRIVE("Google Drive"),
        YOUTUBE("YouTube"),
        DOCS("Documentos"),
        OTRO("Otro");

        private final String nombre;

        TipoEnlace(String nombre) {
            this.nombre = nombre;
        }

        public String getNombre() {
            return nombre;
        }
    }
}