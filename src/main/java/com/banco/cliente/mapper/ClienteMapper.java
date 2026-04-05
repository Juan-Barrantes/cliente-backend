package com.banco.cliente.mapper;

import com.banco.cliente.dto.ClienteRequest;
import com.banco.cliente.dto.ClienteResponse;
import com.banco.cliente.entity.Cliente;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ClienteMapper {

    public Cliente toEntity(ClienteRequest request) {
        Cliente cliente = new Cliente();
        cliente.setTipoDocumento(request.getTipoDocumento());
        cliente.setNumeroDocumento(request.getNumeroDocumento());
        cliente.setNombres(request.getNombres());
        cliente.setApellidos(request.getApellidos());
        cliente.setCorreo(request.getCorreo());
        cliente.setTelefono(request.getTelefono());
        cliente.setFechaNacimiento(request.getFechaNacimiento());
        cliente.setIngresoMensual(request.getIngresoMensual());
        cliente.setScoreRiesgo(request.getScoreRiesgo());
        cliente.setFechaRegistro(LocalDateTime.now());
        return cliente;
    }

    public ClienteResponse toResponse(Cliente cliente) {
        ClienteResponse response = new ClienteResponse();
        response.setIdCliente(cliente.getIdCliente());
        response.setTipoDocumento(cliente.getTipoDocumento());
        response.setNumeroDocumento(cliente.getNumeroDocumento());
        response.setNombres(cliente.getNombres());
        response.setApellidos(cliente.getApellidos());
        response.setCorreo(cliente.getCorreo());
        response.setTelefono(cliente.getTelefono());
        response.setFechaNacimiento(cliente.getFechaNacimiento());
        response.setIngresoMensual(cliente.getIngresoMensual());
        response.setScoreRiesgo(cliente.getScoreRiesgo());
        response.setFechaRegistro(cliente.getFechaRegistro());
        return response;
    }

    public void updateEntity(Cliente cliente, ClienteRequest request) {
        cliente.setTipoDocumento(request.getTipoDocumento());
        cliente.setNumeroDocumento(request.getNumeroDocumento());
        cliente.setNombres(request.getNombres());
        cliente.setApellidos(request.getApellidos());
        cliente.setCorreo(request.getCorreo());
        cliente.setTelefono(request.getTelefono());
        cliente.setFechaNacimiento(request.getFechaNacimiento());
        cliente.setIngresoMensual(request.getIngresoMensual());
        cliente.setScoreRiesgo(request.getScoreRiesgo());
    }
}