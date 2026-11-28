package uts.edu.java.eldesvare.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import uts.edu.java.eldesvare.modelo.Proveedor;

public interface ProveedorRepositorio extends JpaRepository<Proveedor, Integer> {
}