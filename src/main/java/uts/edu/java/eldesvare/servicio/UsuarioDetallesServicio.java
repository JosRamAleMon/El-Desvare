package uts.edu.java.eldesvare.servicio;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import uts.edu.java.eldesvare.modelo.Usuario;
import uts.edu.java.eldesvare.repositorio.UsuarioRepositorio;

@Service
public class UsuarioDetallesServicio implements UserDetailsService {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Override
    public UserDetails loadUserByUsername(String nombreUsuario) throws UsernameNotFoundException {
        Usuario usuario = usuarioRepositorio.findByNombreUsuario(nombreUsuario);
        if (usuario == null) {
            throw new UsernameNotFoundException("Usuario no encontrado");
        }
        // El perfil de la BD ("Administrador" o "Vendedor") se convierte en rol: ADMINISTRADOR o VENDEDOR
        String rol = usuario.getTipoUsuario().getNombre().toUpperCase();
        return User.withUsername(usuario.getNombreUsuario())
                .password(usuario.getClave())
                .roles(rol)
                .build();
    }
}