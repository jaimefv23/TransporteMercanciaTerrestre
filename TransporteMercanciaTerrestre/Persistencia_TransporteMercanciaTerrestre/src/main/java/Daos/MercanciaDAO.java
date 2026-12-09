/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Entidades.MercanciaEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IMercanciaDAO;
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
public class MercanciaDAO implements IMercanciaDAO {

    private IConexion conexion;

    public MercanciaDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public MercanciaEntidad guardar(MercanciaEntidad mercancia) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<MercanciaEntidad> mercancias = bd.getCollection("mercancias", MercanciaEntidad.class);

            mercancias.insertOne(mercancia);

            return mercancia;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public MercanciaEntidad obtenerPorId(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<MercanciaEntidad> mercancias = bd.getCollection("mercancias", MercanciaEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<MercanciaEntidad> resultados = mercancias.find(filtro);

            MercanciaEntidad mercanciaEncontrado = resultados.first();

            return mercanciaEncontrado;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<MercanciaEntidad> obtenerTodos() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<MercanciaEntidad> mercancias = bd.getCollection("mercancias", MercanciaEntidad.class);

            List<MercanciaEntidad> listaMercancias = new ArrayList<>();

            FindIterable<MercanciaEntidad> resultados = mercancias.find();

            resultados.into(listaMercancias);

            return listaMercancias;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public MercanciaEntidad actualizar(MercanciaEntidad mercancia) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<MercanciaEntidad> mercancias = bd.getCollection("mercancias", MercanciaEntidad.class);

            ObjectId id = mercancia.getId();

            Bson filtro = Filters.eq("_id", id);

            Bson cambioAlto = Updates.set("alto", mercancia.getAlto());
            Bson cambioAncho = Updates.set("ancho", mercancia.getAncho());
            Bson cambioCantidad = Updates.set("cantidad", mercancia.getCantidad());
            Bson cambioCondicionEsp = Updates.set("condicionesEspeciales", mercancia.getCondicionesEsp());
            Bson cambioInfoAdicional = Updates.set("infoAdicional", mercancia.getInfoAdicional());
            Bson cambioLargo = Updates.set("largo", mercancia.getLargo());
            Bson cambioNombre = Updates.set("nombre", mercancia.getNombre());
            Bson cambioEmpaque = Updates.set("tipoEmpaque", mercancia.getTipoEmpaque());
            Bson cambioPeso = Updates.set("peso", mercancia.getPeso());

            Bson actualizacion = Updates.combine(
                    cambioAlto,
                    cambioAncho,
                    cambioCantidad,
                    cambioCondicionEsp,
                    cambioInfoAdicional,
                    cambioLargo,
                    cambioNombre,
                    cambioEmpaque,
                    cambioPeso
            );

            UpdateResult resultado = mercancias.updateOne(filtro, actualizacion);

            long documentosEncontrados = resultado.getMatchedCount();

            if (documentosEncontrados == 0) {
                return null;
            }

            return mercancia;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public MercanciaEntidad eliminar(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<MercanciaEntidad> mercancias = bd.getCollection("mercancias", MercanciaEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<MercanciaEntidad> resultados = mercancias.find(filtro);

            MercanciaEntidad mercanciaAEliminar = resultados.first();
            if (mercanciaAEliminar == null) {
                return null;
            }

            DeleteResult resultado = mercancias.deleteOne(filtro);
            long documentosEliminados = resultado.getDeletedCount();
            if (documentosEliminados == 0) {
                return null;
            }
            return mercanciaAEliminar;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }
}