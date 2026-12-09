/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import BOs.ClienteBO;
import BOs.CotizacionBO;
import BOs.EvaluacionTrasladoBO;
import BOs.IClienteBO;
import BOs.ICotizacionBO;
import BOs.IEvaluacionTrasladoBO;
import BOs.IMercanciaBO;
import BOs.IPropuestaOperativaBO;
import BOs.ISolicitudTransporteBO;
import BOs.ITipoUnidadBO;
import BOs.IUsuarioBO;
import BOs.MercanciaBO;
import BOs.PropuestaOperativaBO;
import BOs.SolicitudTransporteBO;
import BOs.TipoUnidadBO;
import BOs.UsuarioBO;
import Conexion.Conexion;
import Conexion.InicializadorDatos;
import Daos.ClienteDAO;
import Daos.OrdenTransporteDAO;
import Daos.SolicitudTransporteDAO;
import Daos.TipoUnidadDAO;
import Daos.UsuarioDAO;
import Excepciones.PersistenciaException;
import Interfaces.IConexion;

/**
 *
 * @author Jaime
 */
public class FabricaBO {
    private static final IConexion conexion = new Conexion();

    static {
        try {
            new InicializadorDatos(conexion).inicializarSiVacio();
        } catch (PersistenciaException e) {

            throw new IllegalStateException("No hay conexión: " + e.getMessage(), e);
        }
    }

    private FabricaBO() {
    }

    public static IUsuarioBO crearUsuarioBO() {
        return new UsuarioBO(new UsuarioDAO(conexion));
    }

    public static IClienteBO crearClienteBO() {
        return new ClienteBO(new ClienteDAO(conexion), new SolicitudTransporteDAO(conexion));
    }

    public static ISolicitudTransporteBO crearSolicitudTransporteBO() {
        return new SolicitudTransporteBO(new SolicitudTransporteDAO(conexion), new ClienteDAO(conexion));
    }

    public static IMercanciaBO crearMercanciaBO() {
        return new MercanciaBO();
    }

    public static IEvaluacionTrasladoBO crearEvaluacionTrasladoBO() {
        return new EvaluacionTrasladoBO();
    }

    public static ITipoUnidadBO crearTipoUnidadBO() {
        return new TipoUnidadBO(new TipoUnidadDAO(conexion));
    }

    public static IPropuestaOperativaBO crearPropuestaOperativaBO() {
        return new PropuestaOperativaBO();
    }

    public static ICotizacionBO crearCotizacionBO() {
        return new CotizacionBO();
    }

    public static IOrdenTransporteBO crearOrdenTransporteBO() {
        return new OrdenTransporteBO(new OrdenTransporteDAO(conexion), new SolicitudTransporteDAO(conexion));
    }
}
