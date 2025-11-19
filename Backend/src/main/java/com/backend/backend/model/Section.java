package com.backend.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.List;
import java.util.ArrayList;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Data
public class Section {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;   // Ej: "Experiencia laboral"
    private Integer orden;   // Para ordenar secciones

    @ManyToOne
    @JsonBackReference
    private Cv cv;

    // Relación con items de la sección
    @OneToMany(mappedBy = "section", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<SectionItem> items = new ArrayList<>();
}
