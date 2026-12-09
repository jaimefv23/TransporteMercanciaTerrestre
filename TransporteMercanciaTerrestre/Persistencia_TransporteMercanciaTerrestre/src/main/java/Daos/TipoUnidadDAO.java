/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Entidades.TipoUnidadEntidad;
import Excepciones.PersistenciaException;
import Interfaces.ITipoUnidadDAO;
import Interfaces.IConexion;
import Interfaces.ITipoUnidadDAO;
import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import java.util.ArrayList;
import java.util.List;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public class TipoUnidadDAO implements ITipoUnidadDAO {

    private IConexion conexion;

    public TipoUnidadDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public TipoUnidadEntidad guardar(TipoUnidadEntidad tipounidad) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<TipoUnidadEntidad> tipounidads = bd.getCollection("tipounidads", TipoUnidadEntidad.class);

            tipounidads.insertOne(tipounidad);

            return tipounidad;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public TipoUnidadEntidad obtenerPorId(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<TipoUnidadEntidad> tipounidads = bd.getCollection("tipounidads", TipoUnidadEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<TipoUnidadEntidad> resultados = tipounidads.find(filtro);

            TipoUnidadEntidad tipounidadEncontrado = resultados.first();

            return tipounidadEncontrado;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<TipoUnidadEntidad> obtenerTodos() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<TipoUnidadEntidad> tipounidads = bd.getCollection("tipounidads", TipoUnidadEntidad.class);

            List<TipoUnidadEntidad> listaTipoUnidads = new ArrayList<>();

            FindIterable<TipoUnidadEntidad> resultados = tipounidads.find();

            resultados.into(listaTipoUnidads);

            return listaTipoUnidads;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public TipoUnidadEntidad actualizar(TipoUnidadEntidad tipounidad) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<TipoUnidadEntidad> tipounidads = bd.getCollection("tipounidads", TipoUnidadEntidad.class);

            ObjectId id = tipounidad.getId();

            Bson filtro = Filters.eq("_id", id);

            Bson cambioCapacidadCarga = Updates.set("capacidadCarga", tipounidad.getCapacidadCarga());
            Bson cambioCapacidadVolumen = Updates.set("capacidadVolumen", tipounidad.getCapacidadVolumen());
            Bson cambioCondicionEspecial = Updates.set("condicionEspecial", tipounidad.getCondicionEspecial());
            Bson cambioNombre = Updates.set("nombre", tipounidad.getNombre());
            Bson cambioTipoCaja = Updates.set("tipoCaja", tipounidad.getTipoCaja());
            

            Bson actualizacion = Updates.combine(
                    cambioCapacidadCarga,
                    cambioCapacidadVolumen,
                    cambioCondicionEspecial,
                    cambioNombre,
                    cambioTipoCaja
            );

            UpdateResult resultado = tipounidads.updateOne(filtro, actualizacion);

            long documentosEncontrados = resultado.getMatchedCount();

            if (documentosEncontrados == 0) {
                return null;
            }

            return tipounidad;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public TipoUnidadEntidad eliminar(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<TipoUnidadEntidad> tipounidads = bd.getCollection("tipounidads", TipoUnidadEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<TipoUnidadEntidad> resultados = tipounidads.find(filtro);

            TipoUnidadEntidad tipounidadAEliminar = resultados.first();
            if (tipounidadAEliminar == null) {
                return null;
            }

            DeleteResult resultado = tipounidads.deleteOne(filtro);
            long documentosEliminados = resultado.getDeletedCount();
            if (documentosEliminados == 0) {
                return null;
            }
            return tipounidadAEliminar;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }
}
