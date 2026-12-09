/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import DTOS.ClienteDTO;
import Entidades.ClienteEntidad;
import Excepciones.PersistenciaException;
import Interfaces.IClienteDAO;
import Interfaces.ISolicitudTransporteDAO;
import Mappers.ClienteMapper;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author Jaime
 */
public class ClienteBO implements IClienteBO {

    private final ClienteMapper mapper;
    private final IClienteDAO clienteDAO;
    private final ISolicitudTransporteDAO solicitudDAO;

    ClienteBO(IClienteDAO clienteDAO, ISolicitudTransporteDAO solicitudDAO) {
        this.mapper = new ClienteMapper();
        this.clienteDAO = clienteDAO;
        this.solicitudDAO = solicitudDAO;
    }

    @Override
    public List<ClienteDTO> consultarTodos() {
        try {
            return mapper.aDTOLista(clienteDAO.obtenerTodos());
        } catch (PersistenciaException ex) {
            System.err.println("Error al encontrar Clientes: " + ex.getMessage());
            throw new IllegalStateException("No se pudieron consultar los clientes", ex);
        }
    }

    @Override
    public List<ClienteDTO> buscar(String texto) {
        String t = texto == null ? "" : texto.trim().toLowerCase();
        List<ClienteEntidad> encontrados = new ArrayList<>();
        try {
            for (ClienteEntidad c : clienteDAO.obtenerTodos()) {
                if (t.isEmpty() || contiene(c.getNombre(), t) || contiene(c.getCorreo(), t)
                        || contiene(c.getTelefono(), t) || contiene(c.getRfc(), t)) {
                    encontrados.add(c);
                }
            }
        } catch (PersistenciaException ex) {
            System.err.println("Error al encontrar Clientes: " + ex.getMessage());
            throw new IllegalStateException("No se pudieron buscar los clientes", ex);
        }
        return mapper.aDTOLista(encontrados);
    }

    @Override
    public ClienteDTO guardar(ClienteDTO cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo");
        }
        ClienteEntidad entidad = mapper.aEntidad(cliente);
        try {
            if (entidad.getId() == null) {
                entidad.setId(new ObjectId());
                clienteDAO.guardar(entidad);
            } else if (!reemplazar(entidad)) {
                clienteDAO.guardar(entidad);
            }
        } catch (PersistenciaException ex) {
            System.err.println("Error al guardar Cliente: " + ex.getMessage());
            throw new IllegalStateException("No se pudo guardar el cliente", ex);
        }
        return mapper.aDTO(entidad);
    }

    @Override
    public boolean actualizar(ClienteDTO cliente) {
        if (cliente == null || cliente.getIdCliente() == null || cliente.getIdCliente().isBlank()) {
            throw new IllegalArgumentException("El cliente a actualizar debe tener idCliente");
        }
        ClienteEntidad entidad = mapper.aEntidad(cliente);
        if (entidad.getId() == null) {
            throw new IllegalArgumentException("El id del cliente no es válido: " + cliente.getIdCliente());
        }
        try {
            return reemplazar(entidad);
        } catch (PersistenciaException ex) {
            System.err.println("Error al actualizar Cliente: " + ex.getMessage());
            throw new IllegalStateException("No se pudo actualizar el cliente", ex);
        }
    }

    // cambia el cliente guardado con el mismo id y actualiza la referencia en sus solicitudes
    private boolean reemplazar(ClienteEntidad entidad) throws PersistenciaException {
        if (clienteDAO.actualizar(entidad) == null) {
            return false;
        }
        solicitudDAO.actualizarCliente(entidad);
        return true;
    }

    private boolean contiene(String valor, String texto) {
        return valor != null && valor.toLowerCase().contains(texto);
    }

}
