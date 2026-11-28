package uts.edu.java.eldesvare.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import uts.edu.java.eldesvare.modelo.TipoUsuario;
import uts.edu.java.eldesvare.modelo.Usuario;
import uts.edu.java.eldesvare.servicio.ITipoUsuarioServicio;
import uts.edu.java.eldesvare.servicio.IUsuarioServicio;

@Controller
@RequestMapping("/views/usuarios")
public class UsuarioController {

    @Autowired
    private IUsuarioServicio usuarioServicio;

    @Autowired
    private ITipoUsuarioServicio grupoServicio;

    @GetMapping
    public String verIndex(Model model) {
        model.addAttribute("listaUsuarios", usuarioServicio.listar());
        return "views/usuarios/usuarios";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        Usuario usuario = new Usuario();
        usuario.setTipoUsuario(new TipoUsuario());
        model.addAttribute("usuario", usuario);
        model.addAttribute("listaGrupos", grupoServicio.listar());
        return "views/usuarios/nuevo_usuario";
    }

    @PostMapping("/save")
    public String guardar(@ModelAttribute Usuario usuario, Model model, RedirectAttributes ra) {
        String error;
        try {
            error = usuarioServicio.crear(usuario);
        } catch (Exception e) {
            error = "No se pudo guardar el usuario.";
        }
        if (error != null) {
            model.addAttribute("mensaje", error);
            model.addAttribute("tipoMensaje", "danger");
            model.addAttribute("listaGrupos", grupoServicio.listar());
            return "views/usuarios/nuevo_usuario";
        }
        ra.addFlashAttribute("mensaje", "Usuario creado correctamente.");
        ra.addFlashAttribute("tipoMensaje", "success");
        return "redirect:/views/usuarios";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable("id") int id, Model model, RedirectAttributes ra) {
        Usuario usuario = usuarioServicio.buscarPorId(id);
        if (usuario == null) {
            ra.addFlashAttribute("mensaje", "El usuario no existe.");
            ra.addFlashAttribute("tipoMensaje", "danger");
            return "redirect:/views/usuarios";
        }
        model.addAttribute("usuario", usuario);
        model.addAttribute("listaGrupos", grupoServicio.listar());
        return "views/usuarios/editar_usuario";
    }

    @PostMapping("/update")
    public String actualizar(@ModelAttribute Usuario usuario, Authentication auth,
                             Model model, RedirectAttributes ra) {
        Usuario original = usuarioServicio.buscarPorId(usuario.getIdUsuario());
        String error = null;

        // Un usuario no puede cambiar su propio grupo (podría quedarse sin acceso)
        if (original != null && original.getNombreUsuario().equals(auth.getName())
                && !original.getTipoUsuario().getIdTipoUsuario()
                        .equals(usuario.getTipoUsuario().getIdTipoUsuario())) {
            error = "No puedes cambiar tu propio grupo.";
        } else {
            try {
                error = usuarioServicio.actualizar(usuario);
            } catch (Exception e) {
                error = "No se pudo actualizar el usuario.";
            }
        }

        if (error != null) {
            model.addAttribute("mensaje", error);
            model.addAttribute("tipoMensaje", "danger");
            model.addAttribute("listaGrupos", grupoServicio.listar());
            return "views/usuarios/editar_usuario";
        }
        ra.addFlashAttribute("mensaje", "Usuario actualizado correctamente.");
        ra.addFlashAttribute("tipoMensaje", "success");
        return "redirect:/views/usuarios";
    }

    @PostMapping("/delete/{id}")
    public String eliminar(@PathVariable("id") int id, Authentication auth, RedirectAttributes ra) {
        Usuario usuario = usuarioServicio.buscarPorId(id);
        if (usuario != null && usuario.getNombreUsuario().equals(auth.getName())) {
            ra.addFlashAttribute("mensaje", "No puedes eliminar tu propio usuario.");
            ra.addFlashAttribute("tipoMensaje", "danger");
            return "redirect:/views/usuarios";
        }
        try {
            usuarioServicio.eliminar(id);
            ra.addFlashAttribute("mensaje", "Usuario eliminado correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("mensaje",
                    "No se pudo eliminar el usuario (puede tener ventas registradas).");
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/usuarios";
    }
}