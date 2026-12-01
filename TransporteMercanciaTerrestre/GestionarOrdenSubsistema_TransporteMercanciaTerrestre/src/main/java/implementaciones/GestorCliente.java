/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;
import BOs.IClienteBO;
import DTOS.ClienteDTO;
import BOs.FabricaBO;
import java.util.List;
import java.util.logging.Logger;

/**
 *
 * @author tolan
 */
    class GestorCliente {
        
    private static final Logger LOG = Logger.getLogger(GestorCliente.class.getName());
    
    private IClienteBO clienteBO;

    public GestorCliente() {
        this.clienteBO = FabricaBO.crearClienteBO();
    }

    public List<ClienteDTO> consultarClientes() {
        return clienteBO.consultarTodos();
    }

    public List<ClienteDTO> buscarClientes(String texto) {
        return clienteBO.buscar(texto);
    }

    public ClienteDTO registrarCliente(ClienteDTO cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente nulo");
        }
        for (ClienteDTO c : clienteBO.buscar(cliente.getRFC())) {
            if (c.getRFC() != null && c.getRFC().equalsIgnoreCase(cliente.getRFC())) {
                LOG.warning("Registro rechazado: ya existe un cliente con el RFC " + cliente.getRFC());
                throw new IllegalArgumentException("Cliente ya registrado (ya existe un cliente con el RFC " + cliente.getRFC() + ")");
            }
        }
        ClienteDTO registrado = clienteBO.guardar(cliente);
        LOG.info("Cliente registrado: " + registrado.getIdCliente() + " - " + registrado.getNombre());
        return registrado;
    }

    public boolean actualizarCliente(ClienteDTO cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente nulo");
        }
        boolean actualizado = clienteBO.actualizar(cliente);
        if (!actualizado) {
            LOG.warning("No se pudo actualizar, cliente no encontrado: " + cliente.getIdCliente());
            throw new IllegalArgumentException("No se encontró al cliente");
        }
        LOG.info("Cliente actualizado: " + cliente.getIdCliente() + " - " + cliente.getNombre());
        return true;
    }
    
}
