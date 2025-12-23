package com.gestion.stockyventasX.dto;


import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter @Setter
@Builder
public class ClienteDTO {
        private Long id_cliente;
        private String nombre;
        private String apellido;
        private String dni;
}
