/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.PropuestaOperativaEntidad;
import Excepciones.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public interface IPropuestaOperativaDAO {
    public PropuestaOperativaEntidad guardar(PropuestaOperativaEntidad propuestaoperativa) throws PersistenciaException;

    public PropuestaOperativaEntidad obtenerPorId(ObjectId id) throws PersistenciaException;

    public List<PropuestaOperativaEntidad> obtenerTodos() throws PersistenciaException;

    public PropuestaOperativaEntidad actualizar(PropuestaOperativaEntidad propuestaoperativa) throws PersistenciaException;

    public PropuestaOperativaEntidad eliminar(ObjectId id) throws PersistenciaException;
}
