package com.backend.backend.service;

import org.springframework.stereotype.Service;
import com.backend.backend.model.*;
import com.backend.backend.repository.*;
import java.util.List;

@Service
public class SectionService {

    private final SectionRepository sectionRepository;
    private final SectionItemRepository itemRepository;
    private final CvRepository cvRepository;

    public SectionService(
            SectionRepository sectionRepository,
            SectionItemRepository itemRepository,
            CvRepository cvRepository) {
        this.sectionRepository = sectionRepository;
        this.itemRepository = itemRepository;
        this.cvRepository = cvRepository;
    }

    public Section crearSeccion(Long cvId, String nombre, Integer orden) {
        Cv cv = cvRepository.findById(cvId)
                .orElseThrow(() -> new RuntimeException("CV no encontrado"));

        Section section = new Section();
        section.setNombre(nombre);
        section.setOrden(orden);
        section.setCv(cv);

        return sectionRepository.save(section);
    }

    public SectionItem agregarItem(Long sectionId, SectionItem item) {
        Section section = sectionRepository.findById(sectionId)
                .orElseThrow(() -> new RuntimeException("Sección no encontrada"));

        item.setSection(section);

        return itemRepository.save(item);
    }

    public List<Section> obtenerSeccionesPorCv(Long cvId) {
        return sectionRepository.findByCvIdOrderByOrdenAsc(cvId);
    }

    public List<SectionItem> obtenerItems(Long sectionId) {
        return itemRepository.findBySectionId(sectionId);
    }

    public Section editarSeccion(Long id, Section datos) {
        Section section = sectionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sección no encontrada"));

        section.setNombre(datos.getNombre());
        section.setOrden(datos.getOrden());

        return sectionRepository.save(section);
    }

    public SectionItem editarItem(Long id, SectionItem datos) {
        SectionItem item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item no encontrado"));

        item.setTitulo(datos.getTitulo());
        item.setDescripcion(datos.getDescripcion());
        item.setExtra(datos.getExtra());
        item.setFechaInicio(datos.getFechaInicio());
        item.setFechaFin(datos.getFechaFin());

        return itemRepository.save(item);
    }

    public void eliminarSeccion(Long id) {
        sectionRepository.deleteById(id);
    }

    public void eliminarItem(Long id) {
        itemRepository.deleteById(id);
    }

}
