package com.gestion.stockyventasX.dto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class DetalleVentaDTO {
    private Long id_detalle;
    private String nombreProd;
    private double cantProduc;
    private double montos;
    private double subtotal;
}
