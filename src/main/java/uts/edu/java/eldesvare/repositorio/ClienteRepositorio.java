package uts.edu.java.eldesvare.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import uts.edu.java.eldesvare.modelo.Cliente;

public interface ClienteRepositorio extends JpaRepository<Cliente, Integer> {
}