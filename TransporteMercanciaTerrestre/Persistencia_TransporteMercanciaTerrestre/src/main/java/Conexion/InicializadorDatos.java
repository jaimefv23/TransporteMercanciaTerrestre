/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexion;

import Entidades.TipoUnidadEntidad;
import Entidades.UsuarioEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IConexion;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author tolan
 */
public class InicializadorDatos {

    // Deben coincidir EXACTAMENTE con los nombres que usan los DAOs
    private static final String COL_USUARIOENTIDADS = "usuarios";
    private static final String COL_CLIENTES = "clientes";
    private static final String COL_TIPOS_UNIDAD = "tipounidads";
    private static final String COL_SOLICITUDES = "solicitudtransportes";

    private final IConexion conexion;

    public InicializadorDatos(IConexion conexion) {
        this.conexion = conexion;
    }

    public void inicializarSiVacio() throws PersistenciaException {
        try {
            MongoDatabase bd = conexion.conexion();
            inicializarUsuario(bd);
            inicializarTiposUnidad(bd);
        } catch (Exception ex) {
            throw new PersistenciaException("No se pudieron cargar los datos iniciales: " + ex.getMessage());
        }
    }

    private void inicializarUsuario(MongoDatabase bd) {
        MongoCollection<UsuarioEntidad> usuarioentidads = bd.getCollection(COL_USUARIOENTIDADS, UsuarioEntidad.class);
        if (usuarioentidads.countDocuments() > 0) {
            return;
        }
        usuarioentidads.insertOne(new UsuarioEntidad(new ObjectId(), "Coordinador", "1234"));
    }

    private void inicializarTiposUnidad(MongoDatabase bd) {
        MongoCollection<TipoUnidadEntidad> tipos = bd.getCollection(COL_TIPOS_UNIDAD, TipoUnidadEntidad.class);
        if (tipos.countDocuments() > 0) {
            return;
        }
        tipos.insertMany(List.of(
                new TipoUnidadEntidad(new ObjectId(), "Camión Refrigerado", 20000, 40, "Refrigerada", "Control de temperatura"),
                new TipoUnidadEntidad(new ObjectId(), "Torton con Cortina", 15000, 35, "Cortina", "Ninguna"),
                new TipoUnidadEntidad(new ObjectId(), "Trailer Caja Seca", 30000, 80, "Seca", "Ninguna"),
                new TipoUnidadEntidad(new ObjectId(), "Camión Plataforma", 25000, 60, "Plataforma", "Maniobras especiales"),
                new TipoUnidadEntidad(new ObjectId(), "Camioneta 3.5 Ton", 3500, 12, "Seca", "Ninguna"),
                new TipoUnidadEntidad(new ObjectId(), "Trailer Refrigerado", 30000, 80, "Refrigerada", "Control de temperatura")
        ));
    }
}
