package uts.edu.java.eldesvare.repositorio;

import org.springframework.data.jpa.repository.JpaRepository;
import uts.edu.java.eldesvare.modelo.Usuario;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Integer> {
    Usuario findByNombreUsuario(String nombreUsuario);
}