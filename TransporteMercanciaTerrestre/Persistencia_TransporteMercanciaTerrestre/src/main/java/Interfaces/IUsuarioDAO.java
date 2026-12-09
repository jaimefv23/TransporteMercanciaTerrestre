/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.UsuarioEntidad;
import Excepciones.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public interface IUsuarioDAO {
    public UsuarioEntidad guardar(UsuarioEntidad usuario) throws PersistenciaException;

    public UsuarioEntidad obtenerPorId(ObjectId id) throws PersistenciaException;

    public List<UsuarioEntidad> obtenerTodos() throws PersistenciaException;

    public UsuarioEntidad actualizar(UsuarioEntidad usuario) throws PersistenciaException;

    public UsuarioEntidad eliminar(ObjectId id) throws PersistenciaException;
}
