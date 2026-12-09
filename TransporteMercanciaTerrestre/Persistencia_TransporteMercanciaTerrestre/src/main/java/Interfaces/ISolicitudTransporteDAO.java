/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.ClienteEntidad;
import Entidades.SolicitudTransporteEntidad;
import Excepciones.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public interface ISolicitudTransporteDAO {
    public SolicitudTransporteEntidad guardar(SolicitudTransporteEntidad solicitudtransporte) throws PersistenciaException;

    public SolicitudTransporteEntidad obtenerPorId(ObjectId id) throws PersistenciaException;

    public List<SolicitudTransporteEntidad> obtenerTodos() throws PersistenciaException;

    public SolicitudTransporteEntidad actualizar(SolicitudTransporteEntidad solicitudtransporte) throws PersistenciaException;

    public SolicitudTransporteEntidad eliminar(ObjectId id) throws PersistenciaException;

    public SolicitudTransporteEntidad obtenerPorFolio(String folio) throws PersistenciaException;

    public List<SolicitudTransporteEntidad> obtenerPorCliente(ObjectId idCliente) throws PersistenciaException;

    public long actualizarCliente(ClienteEntidad cliente) throws PersistenciaException;
}
