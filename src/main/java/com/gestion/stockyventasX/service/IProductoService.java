package com.gestion.stockyventasX.service;

import com.gestion.stockyventasX.dto.ProductoDTO;
import com.gestion.stockyventasX.model.Producto;

import java.util.List;

public interface IProductoService {
    public ProductoDTO crearProductos(ProductoDTO prodDTO);

    public List<ProductoDTO> traerProductos();

    public ProductoDTO traerProducto(Long codigo_prodcuto);

    public ProductoDTO editarProducto(Long codigo_producto, ProductoDTO productoDTO);

    //public void editarProducto(Long id_original, Long id_nueva, String nuevoNombre, String nuevaMarca,
                              //double nuevoCosto, double nueva_cantidad_disponible);

    //public void editarProducto(Producto prod);

    public void eliminarProducto(Long codigo_producto);


    }

