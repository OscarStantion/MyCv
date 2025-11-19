//MI SERVICIO DEL CV
package com.backend.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

// DTOs y Mapper
import com.backend.backend.dto.CvRequestDto;
import com.backend.backend.dto.CvResponseDto;
import com.backend.backend.mapper.CvMapper;

// Modelo y repositorio
import com.backend.backend.model.Cv;
import com.backend.backend.model.Section;
import com.backend.backend.model.SectionItem;
import com.backend.backend.repository.CvRepository;
import com.backend.backend.repository.SectionRepository;
import com.backend.backend.repository.SectionItemRepository;

// Para manejo de archivos (foto)
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.io.IOException;

@Service
public class CvService {

    @Autowired
    private CvRepository repository;

    @Autowired
    private CvMapper mapper;

    @Autowired
    private SectionRepository sectionRepository;

    @Autowired
    private SectionItemRepository itemRepository;

    // Obtener el CV (siempre id=1)
    public CvResponseDto obtenerCv() {
        Cv cv = repository.findById(1L).orElse(null);
        return mapper.toDto(cv);
    }

    // Guardar o actualizar el CV usando DTO
    public CvResponseDto guardarCv(CvRequestDto request) {

        // Buscar si ya existe un CV con ID 1
        Cv cv = repository.findById(1L).orElse(null);

        // Si no existe, crear uno nuevo
        if (cv == null) {
            cv = mapper.toEntity(request);
            cv.setId(1L); // Aseguramos que siempre sea el CV #1
        }
        // Si existe, actualizamos solo los campos del DTO
        else {
            mapper.updateEntity(cv, request);
        }

        // Guardar cambios
        Cv cvGuardado = repository.save(cv);

        // Devolver response DTO
        return mapper.toDto(cvGuardado);
    }

    // MÉTODO PARA ACTUALIZAR SOLO LA FOTO
    public CvResponseDto actualizarFoto(Long id, MultipartFile file) {

        // Buscar el CV por ID
        Cv cv = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("CV no encontrado"));

        if (file.isEmpty()) {
            throw new RuntimeException("El archivo está vacío");
        }

        try {
            // Crear carpeta /uploads si no existe
            Path carpetaUploads = Paths.get("uploads");
            if (!Files.exists(carpetaUploads)) {
                Files.createDirectories(carpetaUploads);
            }

            // Nombre único para el archivo
            String nombreArchivo = System.currentTimeMillis() + "_" + file.getOriginalFilename();
            Path rutaArchivo = carpetaUploads.resolve(nombreArchivo);

            // Guardar archivo en la carpeta
            Files.copy(file.getInputStream(), rutaArchivo, StandardCopyOption.REPLACE_EXISTING);

            // Guardar la URL de la imagen en el CV
            cv.setFotoUrl("/uploads/" + nombreArchivo);

            // Guardar cambios en BD
            Cv cvActualizado = repository.save(cv);

            // Retornar DTO
            return mapper.toDto(cvActualizado);

        } catch (IOException e) {
            throw new RuntimeException("Error al guardar la imagen");
        }
    }

    public Cv obtenerCvCompleto(Long cvId) {
        Cv cv = repository.findById(cvId)
                .orElseThrow(() -> new RuntimeException("CV no encontrado"));

        // Cargar secciones
        List<Section> secciones = sectionRepository.findByCvIdOrderByOrdenAsc(cvId);

        // Cargar items por cada sección
        for (Section s : secciones) {
            List<SectionItem> items = itemRepository.findBySectionId(s.getId());
            s.setItems(items);
        }

        cv.setSecciones(secciones);
        return cv;
    }

}
