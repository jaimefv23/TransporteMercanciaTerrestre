/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Entidades.PuntoTrasladoEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IPuntoTrasladoDAO;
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
public class PuntoTrasladoDAO implements IPuntoTrasladoDAO {

    private IConexion conexion;

    public PuntoTrasladoDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public PuntoTrasladoEntidad guardar(PuntoTrasladoEntidad puntotraslado) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<PuntoTrasladoEntidad> puntotraslados = bd.getCollection("puntotraslados", PuntoTrasladoEntidad.class);

            puntotraslados.insertOne(puntotraslado);

            return puntotraslado;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public PuntoTrasladoEntidad obtenerPorId(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<PuntoTrasladoEntidad> puntotraslados = bd.getCollection("puntotraslados", PuntoTrasladoEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<PuntoTrasladoEntidad> resultados = puntotraslados.find(filtro);

            PuntoTrasladoEntidad puntotrasladoEncontrado = resultados.first();

            return puntotrasladoEncontrado;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<PuntoTrasladoEntidad> obtenerTodos() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<PuntoTrasladoEntidad> puntotraslados = bd.getCollection("puntotraslados", PuntoTrasladoEntidad.class);

            List<PuntoTrasladoEntidad> listaPuntoTraslados = new ArrayList<>();

            FindIterable<PuntoTrasladoEntidad> resultados = puntotraslados.find();

            resultados.into(listaPuntoTraslados);

            return listaPuntoTraslados;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public PuntoTrasladoEntidad actualizar(PuntoTrasladoEntidad puntotraslado) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<PuntoTrasladoEntidad> puntotraslados = bd.getCollection("puntotraslados", PuntoTrasladoEntidad.class);

            ObjectId id = puntotraslado.getId();

            Bson filtro = Filters.eq("_id", id);

            Bson cambioCalle = Updates.set("calle", puntotraslado.getCalle());
            Bson cambioCiudad = Updates.set("ciudad", puntotraslado.getCiudad());
            Bson cambioCodigoPostal = Updates.set("codigoPostal", puntotraslado.getCodigoPostal());
            Bson cambioColonia = Updates.set("colonia", puntotraslado.getColonia());
            Bson cambioEstado = Updates.set("estado", puntotraslado.getEstado());
            Bson cambioInfoAdicional = Updates.set("infoAdicional", puntotraslado.getInfoAdicional());
            Bson cambioNomContacto = Updates.set("nomContacto", puntotraslado.getNomContacto());
            Bson cambioNumero = Updates.set("numero", puntotraslado.getNumero());
            Bson cambioTelContacto = Updates.set("telContacto", puntotraslado.getTelContacto());
            Bson cambioVentanaHoraria = Updates.set("ventanaHoraria", puntotraslado.getVentanaHoraria());

            Bson actualizacion = Updates.combine(
                    cambioCalle,
                    cambioCiudad,
                    cambioCodigoPostal,
                    cambioColonia,
                    cambioEstado,
                    cambioInfoAdicional,
                    cambioNomContacto,
                    cambioNumero,
                    cambioTelContacto,
                    cambioVentanaHoraria
            );

            UpdateResult resultado = puntotraslados.updateOne(filtro, actualizacion);

            long documentosEncontrados = resultado.getMatchedCount();

            if (documentosEncontrados == 0) {
                return null;
            }

            return puntotraslado;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public PuntoTrasladoEntidad eliminar(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<PuntoTrasladoEntidad> puntotraslados = bd.getCollection("puntotraslados", PuntoTrasladoEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<PuntoTrasladoEntidad> resultados = puntotraslados.find(filtro);

            PuntoTrasladoEntidad puntotrasladoAEliminar = resultados.first();
            if (puntotrasladoAEliminar == null) {
                return null;
            }

            DeleteResult resultado = puntotraslados.deleteOne(filtro);
            long documentosEliminados = resultado.getDeletedCount();
            if (documentosEliminados == 0) {
                return null;
            }
            return puntotrasladoAEliminar;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }
}
