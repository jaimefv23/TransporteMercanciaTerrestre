/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Entidades.ServicioPropuestaEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IServicioPropuestaDAO;
import Interfaces.IConexion;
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
public class ServicioPropuestaDAO implements IServicioPropuestaDAO {

    private IConexion conexion;

    public ServicioPropuestaDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public ServicioPropuestaEntidad guardar(ServicioPropuestaEntidad serviciopropuesta) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ServicioPropuestaEntidad> serviciopropuestas = bd.getCollection("serviciopropuestas", ServicioPropuestaEntidad.class);

            serviciopropuestas.insertOne(serviciopropuesta);

            return serviciopropuesta;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public ServicioPropuestaEntidad obtenerPorId(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ServicioPropuestaEntidad> serviciopropuestas = bd.getCollection("serviciopropuestas", ServicioPropuestaEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<ServicioPropuestaEntidad> resultados = serviciopropuestas.find(filtro);

            ServicioPropuestaEntidad serviciopropuestaEncontrado = resultados.first();

            return serviciopropuestaEncontrado;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<ServicioPropuestaEntidad> obtenerTodos() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ServicioPropuestaEntidad> serviciopropuestas = bd.getCollection("serviciopropuestas", ServicioPropuestaEntidad.class);

            List<ServicioPropuestaEntidad> listaServicioPropuestas = new ArrayList<>();

            FindIterable<ServicioPropuestaEntidad> resultados = serviciopropuestas.find();

            resultados.into(listaServicioPropuestas);

            return listaServicioPropuestas;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public ServicioPropuestaEntidad actualizar(ServicioPropuestaEntidad serviciopropuesta) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ServicioPropuestaEntidad> serviciopropuestas = bd.getCollection("serviciopropuestas", ServicioPropuestaEntidad.class);

            ObjectId id = serviciopropuesta.getId();

            Bson filtro = Filters.eq("_id", id);

            Bson cambioServicio = Updates.set("servicio", serviciopropuesta.getServicio());
            Bson cambioObservaciones = Updates.set("observaciones", serviciopropuesta.getObservaciones());

            Bson actualizacion = Updates.combine(
                    cambioServicio,
                    cambioObservaciones
            );

            UpdateResult resultado = serviciopropuestas.updateOne(filtro, actualizacion);

            long documentosEncontrados = resultado.getMatchedCount();

            if (documentosEncontrados == 0) {
                return null;
            }

            return serviciopropuesta;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public ServicioPropuestaEntidad eliminar(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ServicioPropuestaEntidad> serviciopropuestas = bd.getCollection("serviciopropuestas", ServicioPropuestaEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<ServicioPropuestaEntidad> resultados = serviciopropuestas.find(filtro);

            ServicioPropuestaEntidad serviciopropuestaAEliminar = resultados.first();
            if (serviciopropuestaAEliminar == null) {
                return null;
            }

            DeleteResult resultado = serviciopropuestas.deleteOne(filtro);
            long documentosEliminados = resultado.getDeletedCount();
            if (documentosEliminados == 0) {
                return null;
            }
            return serviciopropuestaAEliminar;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }
}
