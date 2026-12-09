/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Daos;

import Entidades.ClienteEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IClienteDAO;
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
public class ClienteDAO implements IClienteDAO {

    private IConexion conexion;

    public ClienteDAO(IConexion conexion) {
        this.conexion = conexion;
    }

    @Override
    public ClienteEntidad guardar(ClienteEntidad cliente) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ClienteEntidad> clientes = bd.getCollection("clientes", ClienteEntidad.class);

            clientes.insertOne(cliente);

            return cliente;
        } catch (Exception ex) {
            System.out.println(ex.getMessage());
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public ClienteEntidad obtenerPorId(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ClienteEntidad> clientes = bd.getCollection("clientes", ClienteEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<ClienteEntidad> resultados = clientes.find(filtro);

            ClienteEntidad clienteEncontrado = resultados.first();

            return clienteEncontrado;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public List<ClienteEntidad> obtenerTodos() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ClienteEntidad> clientes = bd.getCollection("clientes", ClienteEntidad.class);

            List<ClienteEntidad> listaClientes = new ArrayList<>();

            FindIterable<ClienteEntidad> resultados = clientes.find();

            resultados.into(listaClientes);

            return listaClientes;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public ClienteEntidad actualizar(ClienteEntidad cliente) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ClienteEntidad> clientes = bd.getCollection("clientes", ClienteEntidad.class);

            ObjectId id = cliente.getId();

            Bson filtro = Filters.eq("_id", id);

            Bson cambioNombre = Updates.set("nombre", cliente.getNombre());
            Bson cambioCorreo = Updates.set("correo", cliente.getCorreo());
            Bson cambioRfc = Updates.set("rfc", cliente.getRfc());
            Bson cambioTelefono = Updates.set("telefono", cliente.getTelefono());

            Bson actualizacion = Updates.combine(
                    cambioNombre,
                    cambioCorreo,
                    cambioRfc,
                    cambioTelefono
            );

            UpdateResult resultado = clientes.updateOne(filtro, actualizacion);

            long documentosEncontrados = resultado.getMatchedCount();

            if (documentosEncontrados == 0) {
                return null;
            }

            return cliente;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }

    @Override
    public ClienteEntidad eliminar(ObjectId id) throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            MongoCollection<ClienteEntidad> clientes = bd.getCollection("clientes", ClienteEntidad.class);

            Bson filtro = Filters.eq("_id", id);
            FindIterable<ClienteEntidad> resultados = clientes.find(filtro);

            ClienteEntidad clienteAEliminar = resultados.first();
            if (clienteAEliminar == null) {
                return null;
            }

            DeleteResult resultado = clientes.deleteOne(filtro);
            long documentosEliminados = resultado.getDeletedCount();
            if (documentosEliminados == 0) {
                return null;
            }
            return clienteAEliminar;
        } catch (Exception ex) {
            throw new PersistenciaException(ex.getMessage());
        }
    }
}
