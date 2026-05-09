package co.edu.cesde.services.impl;

import co.edu.cesde.exceptions.ClienteNoEncontradoException;
import co.edu.cesde.models.Cliente;
import co.edu.cesde.services.IClientesService;

import java.util.List;

public class ClientesServiceImpl implements IClientesService {

    private final AlmacenVentas almacenVentas;


    public ClientesServiceImpl(AlmacenVentas almacenVentas) {
        this.almacenVentas = almacenVentas;
    }

    @Override
    public void registrarCliente(Cliente cliente) {
        almacenVentas.getClientes().add(cliente);
    }

    @Override
    public List<Cliente> listarClientes() {
        return almacenVentas.getClientes();
    }

    @Override
    public Cliente getCliente(int idCliente) {
        for (Cliente cliente : almacenVentas.getClientes()) {
            if (cliente.getIdCliente() == idCliente) {
                return cliente;
            }
        }
        return null;
    }
    @Override
    public Cliente getCliente(int idCliente) {
        for (Cliente cliente : almacenVentas.getClientes()) {
            if (cliente.getIdCliente() == idCliente) {
                return cliente;
            }
        }
        throw new ClienteNoEncontradoException(idCliente);
    }
}

