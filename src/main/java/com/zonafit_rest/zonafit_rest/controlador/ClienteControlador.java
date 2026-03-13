package com.zonafit_rest.zonafit_rest.controlador;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import com.zonafit_rest.zonafit_rest.dto.ClienteDTO;
import com.zonafit_rest.zonafit_rest.dto.PageResponse;
import com.zonafit_rest.zonafit_rest.excepciones.RecursoNoencontradoExcepcion;
import com.zonafit_rest.zonafit_rest.mapper.ClienteMapper;
import com.zonafit_rest.zonafit_rest.modelo.Cliente;
import com.zonafit_rest.zonafit_rest.servicio.ClienteServicio;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;

@RestController
@Validated
@RequestMapping("zonafit/clientes")
@CrossOrigin(origins = "*", methods = { RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT,
        RequestMethod.DELETE })
public class ClienteControlador {
    private static final Logger logger = LoggerFactory.getLogger(ClienteControlador.class);

    private final ClienteServicio clienteServicio;

    private final ClienteMapper clienteMapper;

    public ClienteControlador(ClienteServicio clienteServicio, ClienteMapper clienteMapper) {
        this.clienteServicio = clienteServicio;
        this.clienteMapper = clienteMapper;
    }

    @GetMapping()
    public ResponseEntity<PageResponse<ClienteDTO>> listarClientes(Pageable pageable) {
        logger.info("ListarClientes: Iniciando la consulta de clientes");
        Page<Cliente> clientesPage = clienteServicio.listarClientes(pageable);
        List<ClienteDTO> clientesDTO = clientesPage
                .getContent()
                .stream()
                .map(clienteMapper::toDTO)
                .toList();
        PageResponse<ClienteDTO> response = new PageResponse<>(
                clientesDTO,
                clientesPage.getNumber(),
                clientesPage.getSize(),
                clientesPage.getTotalElements(),
                clientesPage.getTotalPages());
        logger.info("ListarClientes: Consulta de clientes finalizada");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> obtenerClientePorId(@PathVariable @Positive Long id) {
        logger.info("ObtenerClientePorId: Iniciando la consulta del cliente con ID {}", id);
        Cliente cliente = clienteServicio.obtenerClientePorId(id);
        if (cliente != null) {
            logger.info("ObtenerClientePorId: Consulta del cliente con ID {} finalizada", id);
        } else {
            logger.warn("ObtenerClientePorId: No se encontró el cliente con ID {}", id);
            throw new RecursoNoencontradoExcepcion("No se encontró el cliente con ID " + id);
        }
        return ResponseEntity.ok(cliente);
    }

    @PostMapping()
    public ResponseEntity<Cliente> guardarCliente(@Valid @RequestBody ClienteDTO clienteDTO) {
        logger.info("GuardarCliente: Iniciando el guardado del cliente");

        Cliente nuevoCliente = clienteServicio.guardarCliente(clienteDTO);

        logger.info("GuardarCliente: Guardado del cliente finalizado");
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCliente);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizarCliente(@PathVariable @Positive Long id,
            @Valid @RequestBody ClienteDTO clienteDTO) {
        logger.info("ActualizarCliente: Iniciando la actualización del cliente con ID {}", id);

        Cliente clienteActualizado = clienteServicio.actualizarCliente(id, clienteDTO);
        if (clienteActualizado != null) {
            logger.info("ActualizarCliente: Actualización del cliente con ID {} finalizada", id);
        } else {
            logger.warn("ActualizarCliente: No se encontró el cliente con ID {} para actualizar", id);
            throw new RecursoNoencontradoExcepcion("No se encontró el cliente con ID " + id);
        }
        return ResponseEntity.ok(clienteActualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable @Positive Long id) {
        logger.info("EliminarCliente: Iniciando la eliminación del cliente con ID {}", id);
        boolean resultado = clienteServicio.eliminarCliente(id);
        if (resultado) {
            logger.info("EliminarCliente: Eliminación del cliente con ID {} finalizada", id);
            return ResponseEntity.noContent().build();
        }
        logger.warn("EliminarCliente: No se encontró el cliente con ID {} para eliminar", id);
        throw new RecursoNoencontradoExcepcion("No se encontró el cliente con ID " + id);

    }
}
