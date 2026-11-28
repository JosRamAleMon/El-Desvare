package uts.edu.java.eldesvare.repositorio;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import uts.edu.java.eldesvare.modelo.Producto;

public interface ProductoRepositorio extends JpaRepository<Producto, Integer> {
    List<Producto> findByStockLessThanEqual(int stock);
}