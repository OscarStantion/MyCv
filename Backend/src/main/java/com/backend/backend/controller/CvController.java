//MI CONTROLADOR DEL CV
package com.backend.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.backend.backend.dto.CvRequestDto;
import com.backend.backend.dto.CvResponseDto;
import com.backend.backend.model.Cv;
import com.backend.backend.service.CvService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/cv")
@CrossOrigin(origins = "*")
public class CvController {

    @Autowired
    private CvService service;

    // Obtener CV
    @GetMapping
    public CvResponseDto obtenerCv() {
        return service.obtenerCv();
    }

    // Crear o guardar CV (id siempre será 1)
    @PostMapping
    public CvResponseDto guardarCv(@Valid @RequestBody CvRequestDto dto) {
        return service.guardarCv(dto);
    }

    // Actualizar el CV (PUT)
    @PutMapping("/{id}")
    public CvResponseDto actualizarCv(
            @PathVariable Long id,
            @Valid @RequestBody CvRequestDto request) {

        return service.guardarCv(request); // Reutilizamos lógica
    }

    // Este endpoint recibe la imagen, la guarda y actualiza el campo fotoUrl del CV
    @PutMapping("/{id}/foto")
    public ResponseEntity<CvResponseDto> actualizarFoto(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) {

        CvResponseDto cvDto = service.actualizarFoto(id, file);
        return ResponseEntity.ok(cvDto);
    }

    @GetMapping("/{cvId}/completo")
    public ResponseEntity<Cv> obtenerCvCompleto(@PathVariable Long cvId) {
        return ResponseEntity.ok(service.obtenerCvCompleto(cvId));
    }

}
