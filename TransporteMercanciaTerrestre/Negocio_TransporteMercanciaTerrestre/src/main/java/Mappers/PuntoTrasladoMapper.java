/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Mappers;

import DTOS.PuntoTrasladoDTO;
import Entidades.PuntoTraslado;

/**
 *
 * @author Jaime
 */
public class PuntoTrasladoMapper {
    
     public PuntoTrasladoDTO aDTO(PuntoTraslado punto) {
        if (punto == null) {
            return null;
        }
        PuntoTrasladoDTO dto = new PuntoTrasladoDTO();
        dto.setIdPuntoTraslado(punto.getIdPuntoTraslado());
        dto.setCalle(punto.getCalle());
        dto.setNumero(punto.getNumero());
        dto.setColonia(punto.getColonia());
        dto.setCodigoPostal(punto.getCodigoPostal());
        dto.setCiudad(punto.getCiudad());
        dto.setEstado(punto.getEstado());
        dto.setInfoAdicional(punto.getInfoAdicional());
        dto.setNomContacto(punto.getNomContacto());
        dto.setTelContacto(punto.getTelContacto());
        dto.setVentanaHoraria(punto.getVentanaHoraria());
        return dto;
    }

    public PuntoTraslado aEntidad(PuntoTrasladoDTO dto) {
        if (dto == null) {
            return null;
        }
        return new PuntoTraslado(dto.getIdPuntoTraslado(), dto.getCalle(), dto.getNumero(), dto.getColonia(),
                dto.getCodigoPostal(), dto.getCiudad(), dto.getEstado(), dto.getInfoAdicional(),
                dto.getNomContacto(), dto.getTelContacto(), dto.getVentanaHoraria());
    }
}
