/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.RutaEntidad;
import Excepciones.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public interface IRutaDAO {
    public RutaEntidad guardar(RutaEntidad ruta) throws PersistenciaException;

    public RutaEntidad obtenerPorId(ObjectId id) throws PersistenciaException;

    public List<RutaEntidad> obtenerTodos() throws PersistenciaException;

    public RutaEntidad actualizar(RutaEntidad ruta) throws PersistenciaException;

    public RutaEntidad eliminar(ObjectId id) throws PersistenciaException;
}
