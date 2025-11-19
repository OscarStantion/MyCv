package com.backend.backend.mapper;

import org.springframework.stereotype.Component;
import com.backend.backend.dto.CvRequestDto;
import com.backend.backend.dto.CvResponseDto;
import com.backend.backend.model.Cv;
import java.net.URI;

@Component
public class CvMapper {

    public CvResponseDto toDto(Cv cv) {
        if (cv == null) return null;

        CvResponseDto dto = new CvResponseDto();
        dto.setId(cv.getId());
        dto.setNombre(cv.getNombre());
        dto.setProfesion(cv.getProfesion());
        dto.setDescripcion(cv.getDescripcion());
        dto.setExperiencia(cv.getExperiencia());
        dto.setEducacion(cv.getEducacion());
        dto.setHabilidades(cv.getHabilidades());

        // Normalizar fotoUrl: preferir ruta relativa
        String foto = cv.getFotoUrl();
        if (foto != null) {
            try {
                URI uri = new URI(foto);
                if (uri.getScheme() != null) {
                    String path = uri.getPath();
                    // Si la ruta es sólo "/" la consideramos inválida
                    if (path != null && !path.equals("/")) dto.setFotoUrl(path);
                    else dto.setFotoUrl(null);
                } else {
                    dto.setFotoUrl(foto);
                }
            } catch (Exception e) {
                dto.setFotoUrl(foto);
            }
        }

        return dto;
    }

    public Cv toEntity(CvRequestDto dto) {
        Cv cv = new Cv();
        cv.setNombre(dto.getNombre());
        cv.setProfesion(dto.getProfesion());
        cv.setDescripcion(dto.getDescripcion());
        cv.setExperiencia(dto.getExperiencia());
        cv.setEducacion(dto.getEducacion());
        cv.setHabilidades(dto.getHabilidades());
        cv.setFotoUrl(dto.getFotoUrl());
        return cv;
    }

    public void updateEntity(Cv cv, CvRequestDto dto) {
        cv.setNombre(dto.getNombre());
        cv.setProfesion(dto.getProfesion());
        cv.setDescripcion(dto.getDescripcion());
        cv.setExperiencia(dto.getExperiencia());
        cv.setEducacion(dto.getEducacion());
        cv.setHabilidades(dto.getHabilidades());
        cv.setFotoUrl(dto.getFotoUrl());
    }
}
