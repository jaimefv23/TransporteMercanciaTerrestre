/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Entidades.PropuestaOperativaEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IPropuestaOperativaDAO;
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
public class PropuestaOperativaDAO implements IPropuestaOperativaDAO {

    private IConexion conexion;

    public PropuestaOperativaDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public PropuestaOperativaEntidad guardar(PropuestaOperativaEntidad propuestaoperativa) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<PropuestaOperativaEntidad> propuestaoperativas = bd.getCollection("propuestaoperativas", PropuestaOperativaEntidad.class);

            propuestaoperativas.insertOne(propuestaoperativa);

            return propuestaoperativa;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public PropuestaOperativaEntidad obtenerPorId(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<PropuestaOperativaEntidad> propuestaoperativas = bd.getCollection("propuestaoperativas", PropuestaOperativaEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<PropuestaOperativaEntidad> resultados = propuestaoperativas.find(filtro);

            PropuestaOperativaEntidad propuestaoperativaEncontrado = resultados.first();

            return propuestaoperativaEncontrado;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<PropuestaOperativaEntidad> obtenerTodos() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<PropuestaOperativaEntidad> propuestaoperativas = bd.getCollection("propuestaoperativas", PropuestaOperativaEntidad.class);

            List<PropuestaOperativaEntidad> listaPropuestaOperativas = new ArrayList<>();

            FindIterable<PropuestaOperativaEntidad> resultados = propuestaoperativas.find();

            resultados.into(listaPropuestaOperativas);

            return listaPropuestaOperativas;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public PropuestaOperativaEntidad actualizar(PropuestaOperativaEntidad propuestaoperativa) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<PropuestaOperativaEntidad> propuestaoperativas = bd.getCollection("propuestaoperativas", PropuestaOperativaEntidad.class);

            ObjectId id = propuestaoperativa.getId();

            Bson filtro = Filters.eq("_id", id);

            Bson cambioCotizacion = Updates.set("cotizacion", propuestaoperativa.getCotizacion());
            Bson cambioEstado = Updates.set("estado", propuestaoperativa.getEstado());
            Bson cambioFecha = Updates.set("fecha", propuestaoperativa.getFecha());
            Bson cambioRuta = Updates.set("ruta", propuestaoperativa.getRuta());
            Bson cambioTipoUnidad = Updates.set("tipoUnidad", propuestaoperativa.getTipoUnidad());

            Bson actualizacion = Updates.combine(
                    cambioCotizacion,
                    cambioEstado,
                    cambioFecha,
                    cambioRuta,
                    cambioTipoUnidad
            );

            UpdateResult resultado = propuestaoperativas.updateOne(filtro, actualizacion);

            long documentosEncontrados = resultado.getMatchedCount();

            if (documentosEncontrados == 0) {
                return null;
            }

            return propuestaoperativa;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public PropuestaOperativaEntidad eliminar(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<PropuestaOperativaEntidad> propuestaoperativas = bd.getCollection("propuestaoperativas", PropuestaOperativaEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<PropuestaOperativaEntidad> resultados = propuestaoperativas.find(filtro);

            PropuestaOperativaEntidad propuestaoperativaAEliminar = resultados.first();
            if (propuestaoperativaAEliminar == null) {
                return null;
            }

            DeleteResult resultado = propuestaoperativas.deleteOne(filtro);
            long documentosEliminados = resultado.getDeletedCount();
            if (documentosEliminados == 0) {
                return null;
            }
            return propuestaoperativaAEliminar;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }
}
