package uts.edu.java.eldesvare.repositorio;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import uts.edu.java.eldesvare.modelo.DetalleVenta;

public interface DetalleVentaRepositorio extends JpaRepository<DetalleVenta, Integer> {
    List<DetalleVenta> findByVentaId(int idVenta);
}