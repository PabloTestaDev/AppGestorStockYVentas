package com.gestion.stockyventasX.controller;

import com.gestion.stockyventasX.dto.ClienteDTO;
import com.gestion.stockyventasX.dto.VentaDTO;
import com.gestion.stockyventasX.model.Cliente;
import com.gestion.stockyventasX.model.Producto;
import com.gestion.stockyventasX.model.Venta;
import com.gestion.stockyventasX.service.IVentaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
public class VentaController {

    private IVentaService ventService;
    public VentaController(IVentaService ventService){
        this.ventService = ventService;
    }

    @PostMapping("/ventas/crear")
    public ResponseEntity<VentaDTO> crearVenta(@RequestBody VentaDTO dto){
        VentaDTO creado = ventService.crearVenta(dto);
        return ResponseEntity.created(URI.create("/ventas/crear"+creado.getCodigo_venta())).body(creado);
    }

    @GetMapping("/ventas")
    public ResponseEntity<List<VentaDTO>>traerProductos(){
        return ResponseEntity.ok(ventService.traerVentas());
    }

    @GetMapping("/ventas/{codigo_venta}")
    public ResponseEntity<VentaDTO>traerUnaVenta(@PathVariable Long codigo_venta){
        return ResponseEntity.ok(ventService.traerUnaVenta(codigo_venta));
    }

    @PutMapping("/ventas/editar/{codigo_venta}")
    public ResponseEntity<VentaDTO>editarVenta(@PathVariable Long codigo_venta, @RequestBody VentaDTO dto){
        return ResponseEntity.ok(ventService.editVenta(codigo_venta,dto));
    }


    @DeleteMapping("/ventas/eliminar/{codigo_producto}")
    public ResponseEntity<Void>eliminarVenta(@PathVariable Long codigo_venta){
        ventService.eliminarVenta(codigo_venta);
        return ResponseEntity.noContent().build();
    }

}
