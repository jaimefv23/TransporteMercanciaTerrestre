/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Interfaces;

import Entidades.PuntoTrasladoEntidad;
import Excepciones.PersistenciaException;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public interface IPuntoTrasladoDAO {
    public PuntoTrasladoEntidad guardar(PuntoTrasladoEntidad puntotraslado) throws PersistenciaException;

    public PuntoTrasladoEntidad obtenerPorId(ObjectId id) throws PersistenciaException;

    public List<PuntoTrasladoEntidad> obtenerTodos() throws PersistenciaException;

    public PuntoTrasladoEntidad actualizar(PuntoTrasladoEntidad puntotraslado) throws PersistenciaException;

    public PuntoTrasladoEntidad eliminar(ObjectId id) throws PersistenciaException;
}
