package com.zonafit_rest.zonafit_rest.servicio;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.zonafit_rest.zonafit_rest.dto.ClienteDTO;
import com.zonafit_rest.zonafit_rest.modelo.Cliente;

public interface IClienteServicio {
    public Page<Cliente> listarClientes(Pageable pageable);

    public Cliente obtenerClientePorId(Long id);

    public Cliente guardarCliente(ClienteDTO clienteDTO);

    public Cliente actualizarCliente(Long id, ClienteDTO clienteDTO);

    public boolean eliminarCliente(Long id);
}
