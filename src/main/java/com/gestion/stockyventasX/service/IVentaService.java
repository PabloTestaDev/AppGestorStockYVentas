package com.gestion.stockyventasX.service;

import com.gestion.stockyventasX.dto.VentaDTO;
import com.gestion.stockyventasX.model.Cliente;
import com.gestion.stockyventasX.model.Producto;
import com.gestion.stockyventasX.model.Venta;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface IVentaService {

    public VentaDTO crearVenta(VentaDTO ventDTO);

    public List<VentaDTO> traerVentas();

    public VentaDTO traerUnaVenta(Long codigo_venta);

    public VentaDTO editVenta(Long codigo_venta, VentaDTO ventDTO);

    public void eliminarVenta(Long codigo_venta);
}
