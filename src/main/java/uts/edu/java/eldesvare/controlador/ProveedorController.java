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
import uts.edu.java.eldesvare.modelo.Proveedor;
import uts.edu.java.eldesvare.servicio.IProveedorServicio;

@Controller
@RequestMapping("/views/proveedores")
public class ProveedorController {

    @Autowired
    private IProveedorServicio proveedorServicio;

    @GetMapping
    public String verIndex(Model model) {
        model.addAttribute("listaProveedores", proveedorServicio.listar());
        return "views/proveedores/proveedores";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        model.addAttribute("proveedor", new Proveedor());
        return "views/proveedores/nuevo_proveedor";
    }

    @PostMapping("/save")
    public String guardar(@ModelAttribute Proveedor proveedor, Model model, RedirectAttributes ra) {
        if (proveedorServicio.existe(proveedor.getNit())) {
            model.addAttribute("mensaje", "Ya existe un proveedor con el NIT " + proveedor.getNit() + ".");
            model.addAttribute("tipoMensaje", "danger");
            return "views/proveedores/nuevo_proveedor";
        }
        try {
            proveedorServicio.guardar(proveedor);
            ra.addFlashAttribute("mensaje", "Proveedor creado correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("mensaje", "No se pudo guardar el proveedor.");
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/proveedores";
    }

    @GetMapping("/edit/{nit}")
    public String editar(@PathVariable("nit") int nit, Model model, RedirectAttributes ra) {
        Proveedor proveedor = proveedorServicio.buscarPorId(nit);
        if (proveedor == null) {
            ra.addFlashAttribute("mensaje", "El proveedor no existe.");
            ra.addFlashAttribute("tipoMensaje", "danger");
            return "redirect:/views/proveedores";
        }
        model.addAttribute("proveedor", proveedor);
        return "views/proveedores/editar_proveedor";
    }

    @PostMapping("/update")
    public String actualizar(@ModelAttribute Proveedor proveedor, RedirectAttributes ra) {
        try {
            proveedorServicio.guardar(proveedor);
            ra.addFlashAttribute("mensaje", "Proveedor actualizado correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("mensaje", "No se pudo actualizar el proveedor.");
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/proveedores";
    }

    @PostMapping("/delete/{nit}")
    public String eliminar(@PathVariable("nit") int nit, RedirectAttributes ra) {
        try {
            proveedorServicio.eliminar(nit);
            ra.addFlashAttribute("mensaje", "Proveedor eliminado correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("mensaje",
                    "No se pudo eliminar el proveedor (puede tener productos asociados).");
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/proveedores";
    }
}