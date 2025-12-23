package com.gestion.stockyventasX.dto;


import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class ProductoDTO {
    private Long codigo_producto;
    private String nombreProd;
    private String marca;
    private double costo;
    private double cantidad_disponible;

}