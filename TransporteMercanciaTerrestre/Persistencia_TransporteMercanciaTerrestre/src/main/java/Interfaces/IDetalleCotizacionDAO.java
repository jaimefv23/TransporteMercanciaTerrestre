/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.DetalleCotizacionEntidad;
import Excepciones.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public interface IDetalleCotizacionDAO {
    public DetalleCotizacionEntidad guardar(DetalleCotizacionEntidad detallecotizacion) throws PersistenciaException;

    public DetalleCotizacionEntidad obtenerPorId(ObjectId id) throws PersistenciaException;

    public List<DetalleCotizacionEntidad> obtenerTodos() throws PersistenciaException;

    public DetalleCotizacionEntidad actualizar(DetalleCotizacionEntidad detallecotizacion) throws PersistenciaException;

    public DetalleCotizacionEntidad eliminar(ObjectId id) throws PersistenciaException;
}
