package com.gestion.stockyventasX.repository;

import com.gestion.stockyventasX.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.Optional;

@Repository
public interface IProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto>findByNombre(String nombre);

}
