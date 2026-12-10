/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.RegistroSalidaDTO;
import Entidades.RegistroSalida;

/**
 *
 * @author alex
 */
public class RegistroSalidaMapper {
    
    private final AsignacionOrdenMapper asignacionMapper = new AsignacionOrdenMapper();

    public RegistroSalidaDTO aDTO(RegistroSalida registro) {
        if (registro == null) {
            return null;
        }
        RegistroSalidaDTO dto = new RegistroSalidaDTO();
        dto.setIdRegistroSalida(registro.getIdRegistroSalida());
        dto.setAsignacion(asignacionMapper.aDTO(registro.getAsignacion()));
        dto.setMercanciaCoincide(registro.isMercanciaCoincide());
        dto.setCantidadCorrecta(registro.isCantidadCorrecta());
        dto.setCondicionesVerificadas(registro.isCondicionesVerificadas());
        dto.setOperadorPresente(registro.isOperadorPresente());
        dto.setUnidadCorrecta(registro.isUnidadCorrecta());
        dto.setMercanciaCargada(registro.isMercanciaCargada());
        dto.setFechaSalida(registro.getFechaSalida());
        dto.setRegistradoPor(registro.getRegistradoPor());
        return dto;
    }

    public RegistroSalida aEntidad(RegistroSalidaDTO dto) {
        if (dto == null) {
            return null;
        }
        RegistroSalida registro = new RegistroSalida();
        registro.setIdRegistroSalida(dto.getIdRegistroSalida());
        registro.setAsignacion(asignacionMapper.aEntidad(dto.getAsignacion()));
        registro.setMercanciaCoincide(dto.isMercanciaCoincide());
        registro.setCantidadCorrecta(dto.isCantidadCorrecta());
        registro.setCondicionesVerificadas(dto.isCondicionesVerificadas());
        registro.setOperadorPresente(dto.isOperadorPresente());
        registro.setUnidadCorrecta(dto.isUnidadCorrecta());
        registro.setMercanciaCargada(dto.isMercanciaCargada());
        registro.setFechaSalida(dto.getFechaSalida());
        registro.setRegistradoPor(dto.getRegistradoPor());
        return registro;
    }
}
