/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Entidades.CotizacionEntidad;
import Excepciones.PersistenciaException;
import Interfaces.ICotizacionDAO;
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
public class CotizacionDAO implements ICotizacionDAO {

    private IConexion conexion;

    public CotizacionDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public CotizacionEntidad guardar(CotizacionEntidad cotizacion) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<CotizacionEntidad> cotizacions = bd.getCollection("cotizacions", CotizacionEntidad.class);

            cotizacions.insertOne(cotizacion);

            return cotizacion;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public CotizacionEntidad obtenerPorId(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<CotizacionEntidad> cotizacions = bd.getCollection("cotizacions", CotizacionEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<CotizacionEntidad> resultados = cotizacions.find(filtro);

            CotizacionEntidad cotizacionEncontrado = resultados.first();

            return cotizacionEncontrado;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<CotizacionEntidad> obtenerTodos() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<CotizacionEntidad> cotizacions = bd.getCollection("cotizacions", CotizacionEntidad.class);

            List<CotizacionEntidad> listaCotizacions = new ArrayList<>();

            FindIterable<CotizacionEntidad> resultados = cotizacions.find();

            resultados.into(listaCotizacions);

            return listaCotizacions;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public CotizacionEntidad actualizar(CotizacionEntidad cotizacion) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<CotizacionEntidad> cotizacions = bd.getCollection("cotizacions", CotizacionEntidad.class);

            ObjectId id = cotizacion.getId();

            Bson filtro = Filters.eq("_id", id);

            Bson cambioDescuento = Updates.set("descuento", cotizacion.getDescuento());
            Bson cambioDetalles = Updates.set("detalles", cotizacion.getDetalles());
            Bson cambioEstado = Updates.set("estado", cotizacion.getEstado());
            Bson cambioFechaEmision = Updates.set("fechaEmision", cotizacion.getFechaEmision());
            Bson cambioIva = Updates.set("iva", cotizacion.getIva());
            Bson cambioServicios = Updates.set("servicios", cotizacion.getServicios());
            Bson cambioSubtotal = Updates.set("subtotal", cotizacion.getSubtotal());
            Bson cambioTotal = Updates.set("total", cotizacion.getTotal());

            Bson actualizacion = Updates.combine(
                    cambioDescuento,
                    cambioDetalles,
                    cambioEstado,
                    cambioFechaEmision,
                    cambioIva,
                    cambioServicios,
                    cambioSubtotal,
                    cambioTotal
            );

            UpdateResult resultado = cotizacions.updateOne(filtro, actualizacion);

            long documentosEncontrados = resultado.getMatchedCount();

            if (documentosEncontrados == 0) {
                return null;
            }

            return cotizacion;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public CotizacionEntidad eliminar(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<CotizacionEntidad> cotizacions = bd.getCollection("cotizacions", CotizacionEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<CotizacionEntidad> resultados = cotizacions.find(filtro);

            CotizacionEntidad cotizacionAEliminar = resultados.first();
            if (cotizacionAEliminar == null) {
                return null;
            }

            DeleteResult resultado = cotizacions.deleteOne(filtro);
            long documentosEliminados = resultado.getDeletedCount();
            if (documentosEliminados == 0) {
                return null;
            }
            return cotizacionAEliminar;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }
}
