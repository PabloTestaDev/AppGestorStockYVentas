package com.gestion.stockyventasX.dto;

import com.gestion.stockyventasX.model.Producto;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.time.LocalDate;
import java.util.List;
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class VentaDTO {
    private Long codigo_venta;
    private LocalDate fecha_venta;
    private double total;
    private List<DetalleVentaDTO>listaDetalle;
    private Long id_cliente;
}
