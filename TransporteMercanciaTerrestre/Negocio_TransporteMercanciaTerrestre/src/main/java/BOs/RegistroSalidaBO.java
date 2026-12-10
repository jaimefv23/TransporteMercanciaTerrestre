/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import Almacen.AlmacenTemporal;
import DTOS.RegistroSalidaDTO;
import Entidades.AsignacionOrden;
import Entidades.RegistroSalida;
import Mappers.RegistroSalidaMapper;

/**
 *
 * @author alex
 */
public class RegistroSalidaBO implements IRegistroSalidaBO{

    private final AlmacenTemporal almacen;
    private final RegistroSalidaMapper mapper;
    
    RegistroSalidaBO() {
        this.almacen = AlmacenTemporal.getInstancia();
        this.mapper = new RegistroSalidaMapper();
    }
    
    @Override
    public RegistroSalidaDTO guardar(RegistroSalidaDTO registro) {
        if (registro == null) {
            throw new IllegalArgumentException("El registro de salida no puede ser nulo");
        }

        RegistroSalida entidad = mapper.aEntidad(registro);
       
        for (AsignacionOrden a : almacen.getAsignaciones()) {
            if (a.getIdAsignacion().equals(entidad.getAsignacion().getIdAsignacion())) {
                entidad.setAsignacion(a);
            }
        }
        
        return mapper.aDTO(almacen.agregarRegistroSalida(entidad));
    }
    
}
