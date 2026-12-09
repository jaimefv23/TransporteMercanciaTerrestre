/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.OrdenTransporteEntidad;
import Excepciones.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public interface IOrdenTransporteDAO {
    public OrdenTransporteEntidad guardar(OrdenTransporteEntidad ordentransporte) throws PersistenciaException;

    public OrdenTransporteEntidad obtenerPorId(ObjectId id) throws PersistenciaException;

    public List<OrdenTransporteEntidad> obtenerTodos() throws PersistenciaException;

    public OrdenTransporteEntidad actualizar(OrdenTransporteEntidad ordentransporte) throws PersistenciaException;

    public OrdenTransporteEntidad eliminar(ObjectId id) throws PersistenciaException;

    public OrdenTransporteEntidad obtenerPorFolio(String folio) throws PersistenciaException;
}
