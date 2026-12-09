/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Entidades.RutaEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IRutaDAO;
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
public class RutaDAO implements IRutaDAO {

    private IConexion conexion;

    public RutaDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public RutaEntidad guardar(RutaEntidad ruta) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<RutaEntidad> rutas = bd.getCollection("rutas", RutaEntidad.class);

            rutas.insertOne(ruta);

            return ruta;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public RutaEntidad obtenerPorId(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<RutaEntidad> rutas = bd.getCollection("rutas", RutaEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<RutaEntidad> resultados = rutas.find(filtro);

            RutaEntidad rutaEncontrado = resultados.first();

            return rutaEncontrado;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<RutaEntidad> obtenerTodos() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<RutaEntidad> rutas = bd.getCollection("rutas", RutaEntidad.class);

            List<RutaEntidad> listaRutas = new ArrayList<>();

            FindIterable<RutaEntidad> resultados = rutas.find();

            resultados.into(listaRutas);

            return listaRutas;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public RutaEntidad actualizar(RutaEntidad ruta) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<RutaEntidad> rutas = bd.getCollection("rutas", RutaEntidad.class);

            ObjectId id = ruta.getId();

            Bson filtro = Filters.eq("_id", id);

            Bson cambioDistancia = Updates.set("distanciaKm", ruta.getDistanciaKm());
            Bson cambioNombre = Updates.set("nombre", ruta.getNombre());
            Bson cambioTiempoEstimado = Updates.set("tiempoEstimado", ruta.getTiempoEstimado());
            

            Bson actualizacion = Updates.combine(
                    cambioDistancia,
                    cambioNombre,
                    cambioTiempoEstimado
            );

            UpdateResult resultado = rutas.updateOne(filtro, actualizacion);

            long documentosEncontrados = resultado.getMatchedCount();

            if (documentosEncontrados == 0) {
                return null;
            }

            return ruta;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public RutaEntidad eliminar(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<RutaEntidad> rutas = bd.getCollection("rutas", RutaEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<RutaEntidad> resultados = rutas.find(filtro);

            RutaEntidad rutaAEliminar = resultados.first();
            if (rutaAEliminar == null) {
                return null;
            }

            DeleteResult resultado = rutas.deleteOne(filtro);
            long documentosEliminados = resultado.getDeletedCount();
            if (documentosEliminados == 0) {
                return null;
            }
            return rutaAEliminar;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }
}
