package uts.edu.java.eldesvare.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import uts.edu.java.eldesvare.modelo.Categoria;

public interface CategoriaRepositorio extends JpaRepository<Categoria, Integer> {
}