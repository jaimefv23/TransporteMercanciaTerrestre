/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.MercanciaEntidad;
import Excepciones.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public interface IMercanciaDAO {
    public MercanciaEntidad guardar(MercanciaEntidad mercancia) throws PersistenciaException;

    public MercanciaEntidad obtenerPorId(ObjectId id) throws PersistenciaException;

    public List<MercanciaEntidad> obtenerTodos() throws PersistenciaException;

    public MercanciaEntidad actualizar(MercanciaEntidad mercancia) throws PersistenciaException;

    public MercanciaEntidad eliminar(ObjectId id) throws PersistenciaException;
}
