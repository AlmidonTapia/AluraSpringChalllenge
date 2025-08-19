package com.atapia.AluraSpringChalllenge.dto;

import com.atapia.AluraSpringChalllenge.entity.StatusTopico;
import com.atapia.AluraSpringChalllenge.entity.Topico;

import java.time.LocalDateTime;
import java.util.List;

public record DatosDetalleTopico(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        StatusTopico status,
        String autor,
        String curso,
        List<DatosRespuesta> respuestas) {
    public DatosDetalleTopico(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getStatus(),
                topico.getAutor().getNombre(),
                topico.getCurso().getNombre(),
                topico.getRespuestas().stream()
                        .map(DatosRespuesta::new)
                        .toList());
    }
}
