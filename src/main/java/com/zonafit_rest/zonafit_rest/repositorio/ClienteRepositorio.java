package com.zonafit_rest.zonafit_rest.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;

import com.zonafit_rest.zonafit_rest.modelo.Cliente;

public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {

}
