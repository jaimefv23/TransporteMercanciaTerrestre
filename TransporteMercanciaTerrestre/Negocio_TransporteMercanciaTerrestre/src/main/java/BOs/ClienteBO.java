/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BOs;

import Almacen.AlmacenTemporal;
import DTOS.ClienteDTO;
import Entidades.Cliente;
import Entidades.SolicitudTransporte;
import Mappers.ClienteMapper;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 *
 * @author Jaime
 */
public class ClienteBO implements IClienteBO{

    private final AlmacenTemporal almacen;
    private final ClienteMapper mapper;

    ClienteBO() {
        this.almacen = AlmacenTemporal.getInstancia();
        this.mapper = new ClienteMapper();
    }

    @Override
    public List<ClienteDTO> consultarTodos() {
        return mapper.aDTOLista(almacen.getClientes());
    }

    @Override
    public List<ClienteDTO> buscar(String texto) {
        String t = texto == null ? "" : texto.trim().toLowerCase();
        List<Cliente> encontrados = new ArrayList<>();
        for (Cliente c : almacen.getClientes()) {
            if (t.isEmpty() || contiene(c.getNombre(), t) || contiene(c.getCorreo(), t)
                    || contiene(c.getTelefono(), t) || contiene(c.getRfc(), t)) {
                encontrados.add(c);
            }
        }
        return mapper.aDTOLista(encontrados);
    }

    @Override
    public ClienteDTO guardar(ClienteDTO cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo");
        }
        Cliente entidad = mapper.aEntidad(cliente);
        if (entidad.getIdCliente() == null || entidad.getIdCliente().isBlank()) {
            entidad.setIdCliente("CLI-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        }
        if (!reemplazar(entidad)) {
            almacen.getClientes().add(entidad);
        }
        return mapper.aDTO(entidad);
    }

    @Override
    public boolean actualizar(ClienteDTO cliente) {
        if (cliente == null || cliente.getIdCliente() == null || cliente.getIdCliente().isBlank()) {
            throw new IllegalArgumentException("El cliente a actualizar debe tener idCliente");
        }
        return reemplazar(mapper.aEntidad(cliente));
    }

    // cambia el cliente guardado con el mismo id y actualiza la referencia en sus solicitudes
    private boolean reemplazar(Cliente entidad) {
        List<Cliente> clientes = almacen.getClientes();
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getIdCliente().equals(entidad.getIdCliente())) {
                clientes.set(i, entidad);
                for (SolicitudTransporte s : almacen.getSolicitudes()) {
                    if (s.getCliente() != null && entidad.getIdCliente().equals(s.getCliente().getIdCliente())) {
                        s.setCliente(entidad);
                    }
                }
                return true;
            }
        }
        return false;
    }

    private boolean contiene(String valor, String texto) {
        return valor != null && valor.toLowerCase().contains(texto);
    }
    
}
