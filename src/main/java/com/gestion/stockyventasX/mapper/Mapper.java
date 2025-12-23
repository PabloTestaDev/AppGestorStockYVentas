package com.gestion.stockyventasX.mapper;

import com.gestion.stockyventasX.dto.ClienteDTO;
import com.gestion.stockyventasX.dto.DetalleVentaDTO;
import com.gestion.stockyventasX.dto.ProductoDTO;
import com.gestion.stockyventasX.dto.VentaDTO;
import com.gestion.stockyventasX.model.Cliente;
import com.gestion.stockyventasX.model.Producto;
import com.gestion.stockyventasX.model.Venta;

import java.util.stream.Collectors;


public class Mapper {
    //mappeo prod a proddto
    public static ProductoDTO toDTO(Producto p){
        if(p==null) return null;

        return ProductoDTO.builder().codigo_producto(p.getCodigo_producto())
                .nombreProd(p.getNombre()).marca(p.getMarca())
                .costo(p.getCosto())
                .cantidad_disponible(p.getCantidad_disponible()).build();
    }

    public static ClienteDTO toDTO(Cliente c){
        if(c==null) return null;
        return ClienteDTO.builder().id_cliente(c.getId_cliente()).nombre(c.getNombre()).apellido(c.getApellido()).dni(c.getDni()).build();

    }

    public static VentaDTO toDTO (Venta v){
        if(v==null) return null;
        var detalle = v.getDetVenta().stream().map(det-> DetalleVentaDTO.builder().id_detalle(det.getProdu().getCodigo_producto()).nombreProd(det.getProdu().getNombre())
                .cantProduc(det.getCantProduct()).montos(det.getMontos()).subtotal(det.getMontos()*det.getCantProduct()).build()).collect(Collectors.toList());

        var total = detalle.stream().map(DetalleVentaDTO::getSubtotal).reduce(0.0,Double::sum);

        return VentaDTO.builder().codigo_venta(v.getCodigo_venta()).fecha_venta(v.getFecha_venta()).total(v.getTotal()).id_cliente(v.getUnCliente().getId_cliente()).build();
    }
}
