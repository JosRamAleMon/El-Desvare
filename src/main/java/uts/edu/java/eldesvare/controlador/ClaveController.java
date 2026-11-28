package uts.edu.java.eldesvare.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import uts.edu.java.eldesvare.modelo.CambioClave;
import uts.edu.java.eldesvare.servicio.IUsuarioServicio;

@Controller
@RequestMapping("/views/clave")
public class ClaveController {

    @Autowired
    private IUsuarioServicio usuarioServicio;

    @GetMapping
    public String verFormulario(Model model) {
        model.addAttribute("cambioClave", new CambioClave());
        return "views/clave/cambiar_clave";
    }

    @PostMapping("/save")
    public String guardar(@ModelAttribute CambioClave cambioClave,
                          Authentication auth, RedirectAttributes ra) {
        // auth.getName() es el usuario que inició sesión: solo puede cambiar SU clave
        String error = usuarioServicio.cambiarClave(auth.getName(), cambioClave);
        if (error == null) {
            ra.addFlashAttribute("mensaje", "Clave cambiada correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } else {
            ra.addFlashAttribute("mensaje", error);
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/clave";
    }
}