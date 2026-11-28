package uts.edu.java.eldesvare.controlador;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.ui.Model;
import uts.edu.java.eldesvare.modelo.Usuario;
import uts.edu.java.eldesvare.repositorio.UsuarioRepositorio;

@ControllerAdvice
public class DatosGlobalesAdvice {

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    // Se ejecuta antes de CADA método de CADA controlador
    @ModelAttribute
    public void datosPlantilla(Authentication auth, Model model) {
        model.addAttribute("fechaHora",
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));

        // En /login no hay usuario, auth llega null
        if (auth != null) {
            Usuario usuario = usuarioRepositorio.findByNombreUsuario(auth.getName());
            model.addAttribute("usuarioActual", usuario);
            boolean esAdmin = auth.getAuthorities().stream()
                    .anyMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR"));
            model.addAttribute("esAdmin", esAdmin);
        }
    }
}