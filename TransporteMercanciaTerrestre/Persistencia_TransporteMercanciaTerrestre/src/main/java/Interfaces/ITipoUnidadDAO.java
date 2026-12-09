/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.TipoUnidadEntidad;
import Excepciones.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public interface ITipoUnidadDAO {
    public TipoUnidadEntidad guardar(TipoUnidadEntidad tipounidad) throws PersistenciaException;

    public TipoUnidadEntidad obtenerPorId(ObjectId id) throws PersistenciaException;

    public List<TipoUnidadEntidad> obtenerTodos() throws PersistenciaException;

    public TipoUnidadEntidad actualizar(TipoUnidadEntidad tipounidad) throws PersistenciaException;

    public TipoUnidadEntidad eliminar(ObjectId id) throws PersistenciaException;
}
