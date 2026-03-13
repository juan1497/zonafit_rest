package com.zonafit_rest.zonafit_rest.servicio;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.zonafit_rest.zonafit_rest.dto.ClienteDTO;
import com.zonafit_rest.zonafit_rest.mapper.ClienteMapper;
import com.zonafit_rest.zonafit_rest.modelo.Cliente;
import com.zonafit_rest.zonafit_rest.repositorio.ClienteRepositorio;

@Service
public class ClienteServicio implements IClienteServicio {

    private ClienteRepositorio clienteRepositorio;
    private final ClienteMapper clienteMapper;

    public ClienteServicio(ClienteRepositorio clienteRepositorio, ClienteMapper clienteMapper) {
        this.clienteRepositorio = clienteRepositorio;
        this.clienteMapper = clienteMapper;
    }

    @Override
    public Page<Cliente> listarClientes(Pageable pageable) {
        return clienteRepositorio.findAll(pageable);
    }

    @Override
    public Cliente obtenerClientePorId(Long id) {
        return clienteRepositorio.findById(id).orElse(null);
    }

    @Override
    public Cliente guardarCliente(ClienteDTO clienteDTO) {
        Cliente cliente = clienteMapper.toEntity(clienteDTO);
        return clienteRepositorio.save(cliente);
    }

    @Override
    public Cliente actualizarCliente(Long id, ClienteDTO clienteDTO) {
        Cliente cliente = clienteRepositorio.findById(id).orElse(null);

        if (cliente != null) {
            clienteMapper.updateClienteFromDTO(clienteDTO, cliente);

            return clienteRepositorio.save(cliente);
        }
        return null;
    }

    @Override
    public boolean eliminarCliente(Long id) {
        if (clienteRepositorio.existsById(id)) {
            clienteRepositorio.deleteById(id);
            return true;
        }
        return false;
    }

}
