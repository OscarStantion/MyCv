package com.backend.backend.controller;

import com.backend.backend.model.Section;
import com.backend.backend.model.SectionItem;
import com.backend.backend.service.SectionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class SectionController {

    private final SectionService service;

    public SectionController(SectionService service) {
        this.service = service;
    }

    // Crear una sección dentro del CV
    @PostMapping("/cv/{cvId}/secciones")
    public ResponseEntity<Section> crearSeccion(
            @PathVariable Long cvId,
            @RequestBody Section request) {

        Section nueva = service.crearSeccion(cvId, request.getNombre(), request.getOrden());
        return ResponseEntity.ok(nueva);
    }

    // Agregar un item dentro de una sección
    @PostMapping("/secciones/{sectionId}/items")
    public ResponseEntity<SectionItem> agregarItem(
            @PathVariable Long sectionId,
            @RequestBody SectionItem request) {

        SectionItem nuevo = service.agregarItem(sectionId, request);
        return ResponseEntity.ok(nuevo);
    }

    @GetMapping("/cv/{cvId}/secciones")
    public ResponseEntity<List<Section>> obtenerSecciones(@PathVariable Long cvId) {
        return ResponseEntity.ok(service.obtenerSeccionesPorCv(cvId));
    }

    @GetMapping("/secciones/{sectionId}/items")
    public ResponseEntity<List<SectionItem>> obtenerItems(@PathVariable Long sectionId) {
        return ResponseEntity.ok(service.obtenerItems(sectionId));
    }

    @PutMapping("/secciones/{sectionId}")
    public ResponseEntity<Section> editarSeccion(
            @PathVariable Long sectionId,
            @RequestBody Section request) {

        return ResponseEntity.ok(service.editarSeccion(sectionId, request));
    }

    @PutMapping("/items/{itemId}")
    public ResponseEntity<SectionItem> editarItem(
            @PathVariable Long itemId,
            @RequestBody SectionItem request) {

        return ResponseEntity.ok(service.editarItem(itemId, request));
    }

    @DeleteMapping("/secciones/{sectionId}")
    public ResponseEntity<String> eliminarSeccion(@PathVariable Long sectionId) {
        service.eliminarSeccion(sectionId);
        return ResponseEntity.ok("Sección eliminada");
    }

    @DeleteMapping("/items/{itemId}")
    public ResponseEntity<String> eliminarItem(@PathVariable Long itemId) {
        service.eliminarItem(itemId);
        return ResponseEntity.ok("Ítem eliminado");
    }

}
