/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Entidades.ClienteEntidad;
import Entidades.SolicitudTransporteEntidad;
import Excepciones.PersistenciaException;
import Interfaces.ISolicitudTransporteDAO;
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
public class SolicitudTransporteDAO implements ISolicitudTransporteDAO {

    private IConexion conexion;

    public SolicitudTransporteDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public SolicitudTransporteEntidad obtenerPorFolio(String folio) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<SolicitudTransporteEntidad> solicitudtransportes = bd.getCollection("solicitudtransportes", SolicitudTransporteEntidad.class);

            return solicitudtransportes.find(Filters.eq("folio", folio)).first();
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<SolicitudTransporteEntidad> obtenerPorCliente(ObjectId idCliente) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<SolicitudTransporteEntidad> solicitudtransportes = bd.getCollection("solicitudtransportes", SolicitudTransporteEntidad.class);

            List<SolicitudTransporteEntidad> lista = new ArrayList<>();
            solicitudtransportes.find(Filters.eq("cliente._id", idCliente)).into(lista);
            return lista;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public long actualizarCliente(ClienteEntidad cliente) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<SolicitudTransporteEntidad> solicitudtransportes = bd.getCollection("solicitudtransportes", SolicitudTransporteEntidad.class);

            UpdateResult resultado = solicitudtransportes.updateMany(
                    Filters.eq("cliente._id", cliente.getId()),
                    Updates.set("cliente", cliente));
            return resultado.getModifiedCount();
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public SolicitudTransporteEntidad guardar(SolicitudTransporteEntidad solicitudtransporte) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<SolicitudTransporteEntidad> solicitudtransportes = bd.getCollection("solicitudtransportes", SolicitudTransporteEntidad.class);

            solicitudtransportes.insertOne(solicitudtransporte);

            return solicitudtransporte;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public SolicitudTransporteEntidad obtenerPorId(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<SolicitudTransporteEntidad> solicitudtransportes = bd.getCollection("solicitudtransportes", SolicitudTransporteEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<SolicitudTransporteEntidad> resultados = solicitudtransportes.find(filtro);

            SolicitudTransporteEntidad solicitudtransporteEncontrado = resultados.first();

            return solicitudtransporteEncontrado;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<SolicitudTransporteEntidad> obtenerTodos() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<SolicitudTransporteEntidad> solicitudtransportes = bd.getCollection("solicitudtransportes", SolicitudTransporteEntidad.class);

            List<SolicitudTransporteEntidad> listaSolicitudTransportes = new ArrayList<>();

            FindIterable<SolicitudTransporteEntidad> resultados = solicitudtransportes.find();

            resultados.into(listaSolicitudTransportes);

            return listaSolicitudTransportes;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public SolicitudTransporteEntidad actualizar(SolicitudTransporteEntidad solicitudtransporte) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<SolicitudTransporteEntidad> solicitudtransportes = bd.getCollection("solicitudtransportes", SolicitudTransporteEntidad.class);

            ObjectId id = solicitudtransporte.getId();

            Bson filtro = Filters.eq("_id", id);

            Bson cambioCliente = Updates.set("cliente", solicitudtransporte.getCliente());
            Bson cambioCondiciones = Updates.set("condiciones", solicitudtransporte.getCondiciones());
            Bson cambioOrigen = Updates.set("origen", solicitudtransporte.getOrigen());
            Bson cambioDestino = Updates.set("destino", solicitudtransporte.getDestino());
            Bson cambioEstado = Updates.set("estado", solicitudtransporte.getEstado());
            Bson cambioFechaCarga = Updates.set("fechaCarga", solicitudtransporte.getFechaCarga());
            Bson cambioFechaEntrega = Updates.set("fechaEntrega", solicitudtransporte.getFechaEntrega());
            Bson cambioFechaRegistro = Updates.set("fechaRegistro", solicitudtransporte.getFechaRegistro());
            Bson cambioFolio = Updates.set("folio", solicitudtransporte.getFolio());
            Bson cambioMercancias = Updates.set("mercancias", solicitudtransporte.getMercancias());
            Bson cambioMotivo = Updates.set("motivoCancelacion", solicitudtransporte.getMotivoCancelacion());
            Bson cambioObservaciones = Updates.set("observaciones", solicitudtransporte.getObservaciones());
            Bson cambioPropuesta = Updates.set("propuesta", solicitudtransporte.getPropuesta());

            Bson actualizacion = Updates.combine(
                    cambioCliente,
                    cambioCondiciones,
                    cambioOrigen,
                    cambioDestino,
                    cambioEstado,
                    cambioFechaCarga,
                    cambioFechaEntrega,
                    cambioFechaRegistro,
                    cambioFolio,
                    cambioMercancias,
                    cambioMotivo,
                    cambioObservaciones,
                    cambioPropuesta
            );

            UpdateResult resultado = solicitudtransportes.updateOne(filtro, actualizacion);

            long documentosEncontrados = resultado.getMatchedCount();

            if (documentosEncontrados == 0) {
                return null;
            }

            return solicitudtransporte;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public SolicitudTransporteEntidad eliminar(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<SolicitudTransporteEntidad> solicitudtransportes = bd.getCollection("solicitudtransportes", SolicitudTransporteEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<SolicitudTransporteEntidad> resultados = solicitudtransportes.find(filtro);

            SolicitudTransporteEntidad solicitudtransporteAEliminar = resultados.first();
            if (solicitudtransporteAEliminar == null) {
                return null;
            }

            DeleteResult resultado = solicitudtransportes.deleteOne(filtro);
            long documentosEliminados = resultado.getDeletedCount();
            if (documentosEliminados == 0) {
                return null;
            }
            return solicitudtransporteAEliminar;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }
}
