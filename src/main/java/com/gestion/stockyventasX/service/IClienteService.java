package com.gestion.stockyventasX.service;

import com.gestion.stockyventasX.dto.ClienteDTO;
import com.gestion.stockyventasX.model.Cliente;

import java.util.List;

public interface IClienteService {

    public ClienteDTO crearCliente(ClienteDTO client);

    public List<ClienteDTO> traerClientes();

    public ClienteDTO traerCli(Long id_cliente);

    public ClienteDTO editarCliente(Long id_cliente,ClienteDTO clienteDTO);

    public void eliminarCliente(Long id_cliente);



}
