package uts.edu.java.eldesvare.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import uts.edu.java.eldesvare.modelo.TipoUsuario;

public interface TipoUsuarioRepositorio extends JpaRepository<TipoUsuario, Integer> {
}