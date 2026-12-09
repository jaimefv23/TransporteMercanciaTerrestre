/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Entidades.ServicioEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IServicioDAO;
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
public class ServicioDAO implements IServicioDAO {

    private IConexion conexion;

    public ServicioDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public ServicioEntidad guardar(ServicioEntidad servicio) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ServicioEntidad> servicios = bd.getCollection("servicios", ServicioEntidad.class);

            servicios.insertOne(servicio);

            return servicio;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public ServicioEntidad obtenerPorId(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ServicioEntidad> servicios = bd.getCollection("servicios", ServicioEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<ServicioEntidad> resultados = servicios.find(filtro);

            ServicioEntidad servicioEncontrado = resultados.first();

            return servicioEncontrado;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<ServicioEntidad> obtenerTodos() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ServicioEntidad> servicios = bd.getCollection("servicios", ServicioEntidad.class);

            List<ServicioEntidad> listaServicios = new ArrayList<>();

            FindIterable<ServicioEntidad> resultados = servicios.find();

            resultados.into(listaServicios);

            return listaServicios;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public ServicioEntidad actualizar(ServicioEntidad servicio) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ServicioEntidad> servicios = bd.getCollection("servicios", ServicioEntidad.class);

            ObjectId id = servicio.getId();

            Bson filtro = Filters.eq("_id", id);

            Bson cambioNombre = Updates.set("nombre", servicio.getNombre());
            Bson cambioDescripcion = Updates.set("descripcion", servicio.getDescripcion());
            Bson cambioPrecioReferencia = Updates.set("precioReferencia", servicio.getPrecioReferencia());
            Bson cambioEsObligatorio = Updates.set("esObligatorio", servicio.isEsObligatorio());

            Bson actualizacion = Updates.combine(
                    cambioNombre,
                    cambioDescripcion,
                    cambioPrecioReferencia,
                    cambioEsObligatorio
            );

            UpdateResult resultado = servicios.updateOne(filtro, actualizacion);

            long documentosEncontrados = resultado.getMatchedCount();

            if (documentosEncontrados == 0) {
                return null;
            }

            return servicio;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public ServicioEntidad eliminar(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ServicioEntidad> servicios = bd.getCollection("servicios", ServicioEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<ServicioEntidad> resultados = servicios.find(filtro);

            ServicioEntidad servicioAEliminar = resultados.first();
            if (servicioAEliminar == null) {
                return null;
            }

            DeleteResult resultado = servicios.deleteOne(filtro);
            long documentosEliminados = resultado.getDeletedCount();
            if (documentosEliminados == 0) {
                return null;
            }
            return servicioAEliminar;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }
}
