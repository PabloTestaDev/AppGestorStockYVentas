package com.gestion.stockyventasX.controller;

import com.gestion.stockyventasX.dto.ProductoDTO;
import com.gestion.stockyventasX.model.Producto;
import com.gestion.stockyventasX.service.IProductoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
public class ProductosController {

    private IProductoService prodServ;
    public ProductosController(IProductoService prodServ){
        this.prodServ = prodServ;
    }

    @PostMapping("/productos/crear")
    public ResponseEntity<ProductoDTO> crearProducto(@RequestBody ProductoDTO dto){
        ProductoDTO creado = prodServ.crearProductos(dto);
        return ResponseEntity.created(URI.create("/productos/crear"+creado.getCodigo_producto())).body(creado);
    }

    @GetMapping("/productos")
    public ResponseEntity<List<ProductoDTO>> traerProductos(){
        return ResponseEntity.ok(prodServ.traerProductos());
    }

    @GetMapping("/productos/{codigo_producto}")
    public ResponseEntity<ProductoDTO> traerUnProducto(@PathVariable Long codigo_producto){
        return ResponseEntity.ok(prodServ.traerProducto(codigo_producto));
    }

    @PutMapping("/productos/editar/{codigo_producto}")
    public ResponseEntity<ProductoDTO>editarProducto(@PathVariable Long codigo_producto, @RequestBody ProductoDTO dto){
        return ResponseEntity.ok(prodServ.editarProducto(codigo_producto,dto));
    }

    @DeleteMapping("/productos/eliminar/{codigo_producto}")
    public ResponseEntity<Void>eliminarProducto(@PathVariable Long codigo_producto){
        prodServ.eliminarProducto(codigo_producto);
        return ResponseEntity.noContent().build();
    }


}
