package com.gestion.stockyventasX.service;

import com.gestion.stockyventasX.dto.ClienteDTO;
import com.gestion.stockyventasX.exception.NotFoundException;
import com.gestion.stockyventasX.mapper.Mapper;
import com.gestion.stockyventasX.model.Cliente;
import com.gestion.stockyventasX.repository.IClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService implements IClienteService{
    @Autowired
    private IClienteRepository clientRepository;

    @Override
    public ClienteDTO crearCliente(ClienteDTO client) {
        Cliente cli = Cliente.builder().nombre(client.getNombre()).apellido(client.getApellido()).dni(client.getDni()).build();
        return Mapper.toDTO(clientRepository.save(cli));
    }

    @Override
    public List<ClienteDTO> traerClientes() {
        return clientRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ClienteDTO traerCli(Long id_cliente) {
        return Mapper.toDTO(clientRepository.findById(id_cliente).orElseThrow(()-> new NotFoundException("Cliente no encontrado")));
    }

    @Override
    public ClienteDTO editarCliente(Long id_cliente, ClienteDTO clienteDTO) {
        Cliente cli = clientRepository.findById(id_cliente).orElseThrow(()->new NotFoundException("Cliente no encontrado"));
        cli.setNombre(clienteDTO.getNombre());
        cli.setApellido(clienteDTO.getApellido());
        cli.setDni(clienteDTO.getDni());
        return Mapper.toDTO(clientRepository.save(cli));
    }

    @Override
    public void eliminarCliente(Long id_cliente) {
        if(!clientRepository.existsById(id_cliente)){
            throw new NotFoundException("Cliente no encontrado para la eliminación");
        }
        clientRepository.deleteById(id_cliente);
    }

}
