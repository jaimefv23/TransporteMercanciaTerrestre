/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.ClienteEntidad;
import Excepciones.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public interface IClienteDAO {
    public ClienteEntidad guardar(ClienteEntidad cliente) throws PersistenciaException;

    public ClienteEntidad obtenerPorId(ObjectId id) throws PersistenciaException;

    public List<ClienteEntidad> obtenerTodos() throws PersistenciaException;

    public ClienteEntidad actualizar(ClienteEntidad cliente) throws PersistenciaException;

    public ClienteEntidad eliminar(ObjectId id) throws PersistenciaException;
}
