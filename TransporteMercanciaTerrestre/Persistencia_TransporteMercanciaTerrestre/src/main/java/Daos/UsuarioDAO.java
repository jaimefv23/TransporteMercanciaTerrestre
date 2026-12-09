/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Entidades.UsuarioEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IUsuarioDAO;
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
public class UsuarioDAO implements IUsuarioDAO {

    private IConexion conexion;

    public UsuarioDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public UsuarioEntidad guardar(UsuarioEntidad usuario) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<UsuarioEntidad> usuarios = bd.getCollection("usuarios", UsuarioEntidad.class);

            usuarios.insertOne(usuario);

            return usuario;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public UsuarioEntidad obtenerPorId(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<UsuarioEntidad> usuarios = bd.getCollection("usuarios", UsuarioEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<UsuarioEntidad> resultados = usuarios.find(filtro);

            UsuarioEntidad usuarioEncontrado = resultados.first();

            return usuarioEncontrado;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<UsuarioEntidad> obtenerTodos() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<UsuarioEntidad> usuarios = bd.getCollection("usuarios", UsuarioEntidad.class);

            List<UsuarioEntidad> listaUsuarios = new ArrayList<>();

            FindIterable<UsuarioEntidad> resultados = usuarios.find();

            resultados.into(listaUsuarios);

            return listaUsuarios;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public UsuarioEntidad actualizar(UsuarioEntidad usuario) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<UsuarioEntidad> usuarios = bd.getCollection("usuarios", UsuarioEntidad.class);

            ObjectId id = usuario.getId();

            Bson filtro = Filters.eq("_id", id);

            Bson cambioContrasenia = Updates.set("contrasenia", usuario.getContrasenia());
            Bson cambioNombre = Updates.set("nombre", usuario.getNombre());

            Bson actualizacion = Updates.combine(
                    cambioContrasenia,
                    cambioNombre
            );

            UpdateResult resultado = usuarios.updateOne(filtro, actualizacion);

            long documentosEncontrados = resultado.getMatchedCount();

            if (documentosEncontrados == 0) {
                return null;
            }

            return usuario;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public UsuarioEntidad eliminar(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<UsuarioEntidad> usuarios = bd.getCollection("usuarios", UsuarioEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<UsuarioEntidad> resultados = usuarios.find(filtro);

            UsuarioEntidad usuarioAEliminar = resultados.first();
            if (usuarioAEliminar == null) {
                return null;
            }

            DeleteResult resultado = usuarios.deleteOne(filtro);
            long documentosEliminados = resultado.getDeletedCount();
            if (documentosEliminados == 0) {
                return null;
            }
            return usuarioAEliminar;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }
}
