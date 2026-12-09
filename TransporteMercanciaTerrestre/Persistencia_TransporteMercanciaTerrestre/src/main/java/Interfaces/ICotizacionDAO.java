/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.CotizacionEntidad;
import Excepciones.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public interface ICotizacionDAO {
    public CotizacionEntidad guardar(CotizacionEntidad cotizacion) throws PersistenciaException;

    public CotizacionEntidad obtenerPorId(ObjectId id) throws PersistenciaException;

    public List<CotizacionEntidad> obtenerTodos() throws PersistenciaException;

    public CotizacionEntidad actualizar(CotizacionEntidad cotizacion) throws PersistenciaException;

    public CotizacionEntidad eliminar(ObjectId id) throws PersistenciaException;
}
