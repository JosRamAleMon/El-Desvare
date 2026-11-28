package uts.edu.java.eldesvare.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import uts.edu.java.eldesvare.modelo.TipoUsuario;
import uts.edu.java.eldesvare.servicio.ITipoUsuarioServicio;

@Controller
@RequestMapping("/views/grupos")
public class GrupoController {

    @Autowired
    private ITipoUsuarioServicio grupoServicio;

    @GetMapping
    public String verIndex(Model model) {
        model.addAttribute("listaGrupos", grupoServicio.listar());
        return "views/grupos/grupos";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        model.addAttribute("grupo", new TipoUsuario());
        return "views/grupos/form_grupo";
    }

    // Sirve para crear (id null) y para editar (id con valor)
    @PostMapping("/save")
    public String guardar(@ModelAttribute TipoUsuario grupo, RedirectAttributes ra) {
        boolean esNuevo = grupo.getIdTipoUsuario() == null;
        if (!esNuevo && esGrupoBase(grupoServicio.buscarPorId(grupo.getIdTipoUsuario()))) {
            return rechazarGrupoBase(ra);
        }
        try {
            grupoServicio.guardar(grupo);
            ra.addFlashAttribute("mensaje",
                    esNuevo ? "Grupo creado correctamente." : "Grupo actualizado correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("mensaje", "No se pudo guardar el grupo (el nombre ya puede existir).");
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/grupos";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable("id") int id, Model model, RedirectAttributes ra) {
        TipoUsuario grupo = grupoServicio.buscarPorId(id);
        if (grupo == null) {
            ra.addFlashAttribute("mensaje", "El grupo no existe.");
            ra.addFlashAttribute("tipoMensaje", "danger");
            return "redirect:/views/grupos";
        }
        if (esGrupoBase(grupo)) {
            return rechazarGrupoBase(ra);
        }
        model.addAttribute("grupo", grupo);
        return "views/grupos/form_grupo";
    }

    @PostMapping("/delete/{id}")
    public String eliminar(@PathVariable("id") int id, RedirectAttributes ra) {
        if (esGrupoBase(grupoServicio.buscarPorId(id))) {
            return rechazarGrupoBase(ra);
        }
        try {
            grupoServicio.eliminar(id);
            ra.addFlashAttribute("mensaje", "Grupo eliminado correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("mensaje",
                    "No se pudo eliminar el grupo (puede tener usuarios asociados).");
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/grupos";
    }

    // Administrador y Vendedor son los grupos con permisos definidos: no se tocan
    private boolean esGrupoBase(TipoUsuario grupo) {
        return grupo != null && (grupo.getNombre().equalsIgnoreCase("Administrador")
                || grupo.getNombre().equalsIgnoreCase("Vendedor"));
    }

    private String rechazarGrupoBase(RedirectAttributes ra) {
        ra.addFlashAttribute("mensaje", "Los grupos Administrador y Vendedor no se pueden modificar ni eliminar.");
        ra.addFlashAttribute("tipoMensaje", "danger");
        return "redirect:/views/grupos";
    }
}