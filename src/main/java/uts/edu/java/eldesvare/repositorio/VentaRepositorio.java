package uts.edu.java.eldesvare.repositorio;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import uts.edu.java.eldesvare.modelo.Venta;

public interface VentaRepositorio extends JpaRepository<Venta, Integer> {
    List<Venta> findAllByOrderByIdDesc();
}