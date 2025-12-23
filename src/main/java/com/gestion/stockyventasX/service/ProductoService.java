package com.gestion.stockyventasX.service;

import com.gestion.stockyventasX.dto.ProductoDTO;
import com.gestion.stockyventasX.exception.NotFoundException;
import com.gestion.stockyventasX.mapper.Mapper;
import com.gestion.stockyventasX.model.Producto;
import com.gestion.stockyventasX.model.Venta;
import com.gestion.stockyventasX.repository.IProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService implements IProductoService{

    private final IProductoRepository prodRepository;
    public ProductoService(IProductoRepository prodRepository){
        this.prodRepository = prodRepository;
    }

    @Override
    public ProductoDTO crearProductos(ProductoDTO prodDTO) {
        var prod = Producto.builder().nombre(prodDTO.getNombreProd()).marca(prodDTO.getMarca())
                .costo(prodDTO.getCosto())
                .cantidad_disponible(prodDTO.getCantidad_disponible()).build();
        return Mapper.toDTO(prodRepository.save(prod));
    }

    @Override
    public List<ProductoDTO> traerProductos() {
        return prodRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    @Override
    public ProductoDTO traerProducto(Long codigo_producto) {
        return Mapper.toDTO(prodRepository.findById(codigo_producto).orElseThrow(()-> new NotFoundException("Producto no encontrado")));

    }

    @Override
    public ProductoDTO editarProducto(Long codigo_producto, ProductoDTO productoDTO) {
        Producto prod = prodRepository.findById(codigo_producto).orElseThrow(()-> new NotFoundException("Producto no encontrado"));
        prod.setNombre(productoDTO.getNombreProd());
        prod.setMarca(productoDTO.getMarca());
        prod.setCosto(productoDTO.getCosto());
        prod.setCantidad_disponible(productoDTO.getCantidad_disponible());
        return Mapper.toDTO(prodRepository.save(prod));
    }


    @Override
    public void eliminarProducto(Long codigo_producto) {
        if (!prodRepository.existsById(codigo_producto)){
            throw new NotFoundException("Producto no encontrado para eliminar");
        }
        prodRepository.deleteById(codigo_producto);
    }

    }



