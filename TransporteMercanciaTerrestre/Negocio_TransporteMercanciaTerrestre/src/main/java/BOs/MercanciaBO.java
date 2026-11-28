/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import Almacen.AlmacenTemporal;
import DTOS.MercanciaDTO;
import Entidades.Mercancia;
import Mappers.MercanciaMapper;
import java.util.UUID;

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
        Mercancia entidad = mapper.aEntidad(mercancia);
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
        if (entidad.getIdMercancia() == null || entidad.getIdMercancia().isBlank()) {
            entidad.setIdMercancia("MER-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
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
