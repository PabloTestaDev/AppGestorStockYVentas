package com.gestion.stockyventasX.service;

import com.gestion.stockyventasX.dto.DetalleVentaDTO;
import com.gestion.stockyventasX.dto.VentaDTO;
import com.gestion.stockyventasX.exception.NotFoundException;
import com.gestion.stockyventasX.mapper.Mapper;
import com.gestion.stockyventasX.model.Cliente;
import com.gestion.stockyventasX.model.DetalleVenta;
import com.gestion.stockyventasX.model.Producto;
import com.gestion.stockyventasX.model.Venta;
import com.gestion.stockyventasX.repository.IClienteRepository;
import com.gestion.stockyventasX.repository.IProductoRepository;
import com.gestion.stockyventasX.repository.IVentaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VentaService implements IVentaService {
    private IVentaRepository venRepository;
    private IProductoRepository prodRepository;
    private IClienteRepository clientRepository;

    public VentaService(IVentaRepository venRepository, IProductoRepository prodRepository, IClienteRepository clientRepository){
        this.venRepository = venRepository;
        this.prodRepository = prodRepository;
        this.clientRepository = clientRepository;
    }

    @Override
    public VentaDTO crearVenta(VentaDTO ventDTO) {

        if(ventDTO==null) throw new RuntimeException("VentaDTO es null");
        if(ventDTO.getId_cliente() == null) throw new RuntimeException("Debe indicar cliente");
        if(ventDTO.getListaDetalle()== null || ventDTO.getListaDetalle().isEmpty()) throw new RuntimeException("La lista debe incluir al menos un producto");

        Cliente cli = clientRepository.findById(ventDTO.getId_cliente()).orElse(null);
        if(cli==null){
            throw new NotFoundException("Cliente no encontrado");
        }
        Venta vent = new Venta();
        vent.setFecha_venta(ventDTO.getFecha_venta());
        vent.setTotal(ventDTO.getTotal());
        vent.setUnCliente(cli);

        List<DetalleVenta>detaVentas = new ArrayList<>();
        Double totalCalculado = 0.0;
        for(DetalleVentaDTO detDTO: ventDTO.getListaDetalle()){
            Producto pro = prodRepository.findByNombre(detDTO.getNombreProd()).orElse(null);
            if(pro==null){
                throw new NotFoundException("Producto no encontrado"+detDTO.getNombreProd());
            }
            pro.setCantidad_disponible(pro.getCantidad_disponible()-detDTO.getCantProduc());
            prodRepository.save(pro);

            DetalleVenta detalleVenta = new DetalleVenta();
            detalleVenta.setVenta(vent);
            detalleVenta.setProdu(pro);
            detalleVenta.setMontos(detDTO.getMontos());
            detalleVenta.setCantProduct(detDTO.getCantProduc());

            detaVentas.add(detalleVenta);
            totalCalculado = totalCalculado+(detDTO.getMontos()*detDTO.getCantProduc());
        }
        vent.setDetVenta(detaVentas);
        vent = venRepository.save(vent);
        VentaDTO salDTO = Mapper.toDTO(vent);
        return salDTO;
    }

    @Override
    public List<VentaDTO> traerVentas() {
        List<Venta>listaVentas = venRepository.findAll();
        List<VentaDTO>ventasDTO = new ArrayList<>();
        VentaDTO dto;

        for(Venta ven:listaVentas){
            dto= Mapper.toDTO(ven);
            ventasDTO.add(dto);
        }
    return ventasDTO;
    }

    @Override
    public VentaDTO traerUnaVenta(Long codigo_venta) {
        return Mapper.toDTO(venRepository.findById(codigo_venta).orElseThrow(()-> new NotFoundException("Código de venta no encontrado")));
    }

    @Override
    public VentaDTO editVenta(Long codigo_venta, VentaDTO ventDTO) {
        Venta ven = venRepository.findById(codigo_venta).orElse(null);
        if(ven==null)throw new NotFoundException("No se ha encontrado venta");

        if(ventDTO.getFecha_venta() != null) {
            ven.setFecha_venta(ventDTO.getFecha_venta());
        }
        if(ventDTO.getTotal() >= 0.0){
            ven.setTotal(ventDTO.getTotal());
        }
        if (ventDTO.getId_cliente() != null) {

            Cliente cli = clientRepository.findById(ventDTO.getId_cliente()).orElseThrow(()-> new NotFoundException("cliente no encontrado"));
            ven.setUnCliente(cli);
        }
        venRepository.save(ven);
        VentaDTO salidaDTO = Mapper.toDTO(ven);
        return salidaDTO;
    }

    @Override
    public void eliminarVenta(Long codigo_venta) {
        Venta ven = venRepository.findById(codigo_venta).orElse(null);
        if(ven==null) throw new NotFoundException("No se ha encontrado venta");
        venRepository.deleteById(codigo_venta);
    }
}

