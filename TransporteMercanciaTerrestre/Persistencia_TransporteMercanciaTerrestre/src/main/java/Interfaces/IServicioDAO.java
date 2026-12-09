/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.ServicioEntidad;
import Excepciones.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public interface IServicioDAO {
    public ServicioEntidad guardar(ServicioEntidad servicio) throws PersistenciaException;

    public ServicioEntidad obtenerPorId(ObjectId id) throws PersistenciaException;

    public List<ServicioEntidad> obtenerTodos() throws PersistenciaException;

    public ServicioEntidad actualizar(ServicioEntidad servicio) throws PersistenciaException;

    public ServicioEntidad eliminar(ObjectId id) throws PersistenciaException;
}
