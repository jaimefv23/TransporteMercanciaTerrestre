/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import DTOS.MercanciaDTO;
import Entidades.MercanciaEntidad;
import Mappers.MercanciaMapper;
import org.bson.types.ObjectId;

/**
 *
 * @author Jaime
 */
public class MercanciaBO implements IMercanciaBO {
    
     private final MercanciaMapper mapper;

    MercanciaBO() {
        this.mapper = new MercanciaMapper();
    }

    @Override
    public MercanciaDTO agregar(MercanciaDTO mercancia) {
        if (mercancia == null) {
            throw new IllegalArgumentException("La mercancía no puede ser nula");
        }
        MercanciaEntidad entidad = mapper.aEntidad(mercancia);
        if (entidad.getNombre() == null || entidad.getNombre().isBlank()) {
            throw new IllegalArgumentException("El concepto de la mercancía es obligatorio");
        }
        if (entidad.getCantidad() <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser mayor a cero");
        }
        if (entidad.getPeso() <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor a cero");
        }
        if (entidad.getLargo() <= 0 || entidad.getAncho() <= 0 || entidad.getAlto() <= 0) {
            throw new IllegalArgumentException("Las dimensiones deben ser mayores a cero");
        }
        if (entidad.getId() == null) {
            entidad.setId(new ObjectId());
        }
        if (entidad.getCondicionesEsp() == null || entidad.getCondicionesEsp().isBlank()) {
            entidad.setCondicionesEsp("Ninguna");
        }
        if (entidad.getInfoAdicional() == null || entidad.getInfoAdicional().isBlank()) {
            entidad.setInfoAdicional("N/A");
        }
        return mapper.aDTO(entidad);
    }


}
