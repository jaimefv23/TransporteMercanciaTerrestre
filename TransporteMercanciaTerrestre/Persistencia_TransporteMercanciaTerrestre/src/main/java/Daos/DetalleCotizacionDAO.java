/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Entidades.DetalleCotizacionEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IDetalleCotizacionDAO;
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
public class DetalleCotizacionDAO implements IDetalleCotizacionDAO {

    private IConexion conexion;

    public DetalleCotizacionDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public DetalleCotizacionEntidad guardar(DetalleCotizacionEntidad detallecotizacion) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<DetalleCotizacionEntidad> detallecotizacions = bd.getCollection("detallecotizacions", DetalleCotizacionEntidad.class);

            detallecotizacions.insertOne(detallecotizacion);

            return detallecotizacion;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public DetalleCotizacionEntidad obtenerPorId(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<DetalleCotizacionEntidad> detallecotizacions = bd.getCollection("detallecotizacions", DetalleCotizacionEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<DetalleCotizacionEntidad> resultados = detallecotizacions.find(filtro);

            DetalleCotizacionEntidad detallecotizacionEncontrado = resultados.first();

            return detallecotizacionEncontrado;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<DetalleCotizacionEntidad> obtenerTodos() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<DetalleCotizacionEntidad> detallecotizacions = bd.getCollection("detallecotizacions", DetalleCotizacionEntidad.class);

            List<DetalleCotizacionEntidad> listaDetalleCotizacions = new ArrayList<>();

            FindIterable<DetalleCotizacionEntidad> resultados = detallecotizacions.find();

            resultados.into(listaDetalleCotizacions);

            return listaDetalleCotizacions;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public DetalleCotizacionEntidad actualizar(DetalleCotizacionEntidad detallecotizacion) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<DetalleCotizacionEntidad> detallecotizacions = bd.getCollection("detallecotizacions", DetalleCotizacionEntidad.class);

            ObjectId id = detallecotizacion.getId();

            Bson filtro = Filters.eq("_id", id);

            Bson cambioCantidad = Updates.set("cantidad", detallecotizacion.getCantidad());
            Bson cambioDescripcion = Updates.set("descripcion", detallecotizacion.getDescripcion());
            Bson cambioImporte = Updates.set("importe", detallecotizacion.getImporte());
            Bson cambioPrecioUnitario = Updates.set("precioUnitario", detallecotizacion.getPrecioUnitario());
            Bson cambioTipoConcepto = Updates.set("tipoConcepto", detallecotizacion.getTipoConcepto());

            Bson actualizacion = Updates.combine(
                    cambioCantidad,
                    cambioDescripcion,
                    cambioImporte,
                    cambioPrecioUnitario,
                    cambioTipoConcepto
            );

            UpdateResult resultado = detallecotizacions.updateOne(filtro, actualizacion);

            long documentosEncontrados = resultado.getMatchedCount();

            if (documentosEncontrados == 0) {
                return null;
            }

            return detallecotizacion;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public DetalleCotizacionEntidad eliminar(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<DetalleCotizacionEntidad> detallecotizacions = bd.getCollection("detallecotizacions", DetalleCotizacionEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<DetalleCotizacionEntidad> resultados = detallecotizacions.find(filtro);

            DetalleCotizacionEntidad detallecotizacionAEliminar = resultados.first();
            if (detallecotizacionAEliminar == null) {
                return null;
            }

            DeleteResult resultado = detallecotizacions.deleteOne(filtro);
            long documentosEliminados = resultado.getDeletedCount();
            if (documentosEliminados == 0) {
                return null;
            }
            return detallecotizacionAEliminar;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }
}
