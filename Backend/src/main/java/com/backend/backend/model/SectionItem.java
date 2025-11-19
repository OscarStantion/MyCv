package com.backend.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Data
public class SectionItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String descripcion;
    private String extra;
    private String fechaInicio;
    private String fechaFin;

    @ManyToOne
    @JsonBackReference
    private Section section;
}
