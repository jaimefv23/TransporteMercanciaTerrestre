/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Entidades.OrdenTransporteEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IOrdenTransporteDAO;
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
public class OrdenTransporteDAO implements IOrdenTransporteDAO {

    private IConexion conexion;

    public OrdenTransporteDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public OrdenTransporteEntidad obtenerPorFolio(String folio) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<OrdenTransporteEntidad> ordentransportes = bd.getCollection("ordentransportes", OrdenTransporteEntidad.class);

            return ordentransportes.find(Filters.eq("folio", folio)).first();
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public OrdenTransporteEntidad guardar(OrdenTransporteEntidad ordentransporte) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<OrdenTransporteEntidad> ordentransportes = bd.getCollection("ordentransportes", OrdenTransporteEntidad.class);

            ordentransportes.insertOne(ordentransporte);

            return ordentransporte;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public OrdenTransporteEntidad obtenerPorId(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<OrdenTransporteEntidad> ordentransportes = bd.getCollection("ordentransportes", OrdenTransporteEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<OrdenTransporteEntidad> resultados = ordentransportes.find(filtro);

            OrdenTransporteEntidad ordentransporteEncontrado = resultados.first();

            return ordentransporteEncontrado;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<OrdenTransporteEntidad> obtenerTodos() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<OrdenTransporteEntidad> ordentransportes = bd.getCollection("ordentransportes", OrdenTransporteEntidad.class);

            List<OrdenTransporteEntidad> listaOrdenTransportes = new ArrayList<>();

            FindIterable<OrdenTransporteEntidad> resultados = ordentransportes.find();

            resultados.into(listaOrdenTransportes);

            return listaOrdenTransportes;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public OrdenTransporteEntidad actualizar(OrdenTransporteEntidad ordentransporte) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<OrdenTransporteEntidad> ordentransportes = bd.getCollection("ordentransportes", OrdenTransporteEntidad.class);

            ObjectId id = ordentransporte.getId();

            Bson filtro = Filters.eq("_id", id);

            Bson cambioCondicionesAcordadas = Updates.set("condicionesAcordadas", ordentransporte.getCondicionesAcordadas());
            Bson cambioCotizacion = Updates.set("cotizacion", ordentransporte.getCotizacion());
            Bson cambioEstado = Updates.set("estado", ordentransporte.getEstado());
            Bson cambioFechaEmision = Updates.set("fechaEmision", ordentransporte.getFechaEmision());
            Bson cambioFolio = Updates.set("folio", ordentransporte.getFolio());
            Bson cambioImporteAutorizado = Updates.set("importeAutorizado", ordentransporte.getImporteAutorizado());
            Bson cambioSolicitud = Updates.set("solicitud", ordentransporte.getSolicitud());

            Bson actualizacion = Updates.combine(
                    cambioCondicionesAcordadas,
                    cambioCotizacion,
                    cambioEstado,
                    cambioFechaEmision,
                    cambioFolio,
                    cambioImporteAutorizado,
                    cambioSolicitud
            );

            UpdateResult resultado = ordentransportes.updateOne(filtro, actualizacion);

            long documentosEncontrados = resultado.getMatchedCount();

            if (documentosEncontrados == 0) {
                return null;
            }

            return ordentransporte;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public OrdenTransporteEntidad eliminar(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<OrdenTransporteEntidad> ordentransportes = bd.getCollection("ordentransportes", OrdenTransporteEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<OrdenTransporteEntidad> resultados = ordentransportes.find(filtro);

            OrdenTransporteEntidad ordentransporteAEliminar = resultados.first();
            if (ordentransporteAEliminar == null) {
                return null;
            }

            DeleteResult resultado = ordentransportes.deleteOne(filtro);
            long documentosEliminados = resultado.getDeletedCount();
            if (documentosEliminados == 0) {
                return null;
            }
            return ordentransporteAEliminar;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }
}
