package com.gestion.stockyventasX.controller;

import com.gestion.stockyventasX.dto.ClienteDTO;
import com.gestion.stockyventasX.dto.ProductoDTO;
import com.gestion.stockyventasX.model.Cliente;
import com.gestion.stockyventasX.service.IClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
public class ClienteController {

    private IClienteService clientServ;
    public ClienteController(IClienteService clientService) {
        this.clientServ = clientServ;
    }


    @PostMapping("/clientes/crear")
    public ResponseEntity <ClienteDTO> crearCliente (@RequestBody ClienteDTO dto){
        ClienteDTO creado = clientServ.crearCliente(dto);
        return ResponseEntity.created(URI.create("/clientes/crear"+creado.getId_cliente())).body(creado);
    }

    @GetMapping("/clientes")
    public ResponseEntity<List<ClienteDTO>> traerClientes(){
        return ResponseEntity.ok(clientServ.traerClientes());
    }

    @GetMapping("/clientes/{id_cliente}")
    public ResponseEntity<ClienteDTO> traerUnCliente(@PathVariable Long id_cliente){
        return ResponseEntity.ok(clientServ.traerCli(id_cliente));
    }


    @PutMapping("/clientes/editar/{id_cliente}")
    public ResponseEntity<ClienteDTO>editarCliente(@PathVariable Long id_cliente, @RequestBody ClienteDTO dto){
        return ResponseEntity.ok(clientServ.editarCliente(id_cliente,dto));
    }


    @DeleteMapping("/clientes/eliminar/{id_cliente}")
    public ResponseEntity<Void>eliminarCliente(@PathVariable Long id_cliente){
        clientServ.eliminarCliente(id_cliente);
        return ResponseEntity.noContent().build();
    }

}
