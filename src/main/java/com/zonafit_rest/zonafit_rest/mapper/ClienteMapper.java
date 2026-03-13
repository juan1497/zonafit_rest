package com.zonafit_rest.zonafit_rest.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.zonafit_rest.zonafit_rest.dto.ClienteDTO;
import com.zonafit_rest.zonafit_rest.modelo.Cliente;

@Mapper(componentModel = "spring")
public interface ClienteMapper {
    @Mapping(target = "id", ignore = true)
    Cliente toEntity(ClienteDTO clienteDTO);

    ClienteDTO toDTO(Cliente cliente);

    @Mapping(target = "id", ignore = true)
    void updateClienteFromDTO(ClienteDTO dto, @MappingTarget Cliente entity);
}
