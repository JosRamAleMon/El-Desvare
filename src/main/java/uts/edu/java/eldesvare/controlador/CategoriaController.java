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
import uts.edu.java.eldesvare.modelo.Categoria;
import uts.edu.java.eldesvare.servicio.ICategoriaServicio;

@Controller
@RequestMapping("/views/categorias")
public class CategoriaController {

    @Autowired
    private ICategoriaServicio categoriaServicio;

    @GetMapping
    public String verIndex(Model model) {
        model.addAttribute("listaCategorias", categoriaServicio.listar());
        return "views/categorias/categorias";
    }

    @GetMapping("/new")
    public String nueva(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "views/categorias/form_categoria";
    }

    // Sirve para crear (id null) y para editar (id con valor)
    @PostMapping("/save")
    public String guardar(@ModelAttribute Categoria categoria, RedirectAttributes ra) {
        boolean esNueva = categoria.getIdCategoria() == null;
        try {
            categoriaServicio.guardar(categoria);
            ra.addFlashAttribute("mensaje",
                    esNueva ? "Categoría creada correctamente." : "Categoría actualizada correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("mensaje", "No se pudo guardar la categoría.");
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/categorias";
    }

    @GetMapping("/edit/{id}")
    public String editar(@PathVariable("id") int id, Model model, RedirectAttributes ra) {
        Categoria categoria = categoriaServicio.buscarPorId(id);
        if (categoria == null) {
            ra.addFlashAttribute("mensaje", "La categoría no existe.");
            ra.addFlashAttribute("tipoMensaje", "danger");
            return "redirect:/views/categorias";
        }
        model.addAttribute("categoria", categoria);
        return "views/categorias/form_categoria";
    }

    @PostMapping("/delete/{id}")
    public String eliminar(@PathVariable("id") int id, RedirectAttributes ra) {
        try {
            categoriaServicio.eliminar(id);
            ra.addFlashAttribute("mensaje", "Categoría eliminada correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("mensaje",
                    "No se pudo eliminar la categoría (puede tener productos asociados).");
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/categorias";
    }
}