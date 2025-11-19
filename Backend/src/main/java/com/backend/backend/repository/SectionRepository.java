package com.backend.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.backend.backend.model.Section;
import java.util.List;

public interface SectionRepository extends JpaRepository<Section, Long> {

    // 🔹 Obtener todas las secciones de un CV ordenadas
    List<Section> findByCvIdOrderByOrdenAsc(Long cvId);
}
