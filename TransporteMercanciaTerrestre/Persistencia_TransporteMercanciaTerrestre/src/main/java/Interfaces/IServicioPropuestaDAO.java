/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.ServicioPropuestaEntidad;
import Excepciones.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public interface IServicioPropuestaDAO {
    public ServicioPropuestaEntidad guardar(ServicioPropuestaEntidad serviciopropuesta) throws PersistenciaException;

    public ServicioPropuestaEntidad obtenerPorId(ObjectId id) throws PersistenciaException;

    public List<ServicioPropuestaEntidad> obtenerTodos() throws PersistenciaException;

    public ServicioPropuestaEntidad actualizar(ServicioPropuestaEntidad serviciopropuesta) throws PersistenciaException;

    public ServicioPropuestaEntidad eliminar(ObjectId id) throws PersistenciaException;
}
