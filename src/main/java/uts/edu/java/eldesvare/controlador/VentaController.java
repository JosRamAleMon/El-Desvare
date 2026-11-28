package uts.edu.java.eldesvare.controlador;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import uts.edu.java.eldesvare.modelo.Venta;
import uts.edu.java.eldesvare.servicio.IVentaServicio;

@Controller
@RequestMapping("/views/ventas")
public class VentaController {

    @Autowired
    private IVentaServicio ventaServicio;

    @GetMapping
    public String verIndex(Model model) {
        model.addAttribute("listaVentas", ventaServicio.listar());
        return "views/ventas/ventas";
    }

    @GetMapping("/detalle/{id}")
    public String verDetalle(@PathVariable("id") int id, Model model, RedirectAttributes ra) {
        Venta venta = ventaServicio.buscarPorId(id);
        if (venta == null) {
            ra.addFlashAttribute("mensaje", "La venta no existe.");
            ra.addFlashAttribute("tipoMensaje", "danger");
            return "redirect:/views/ventas";
        }
        model.addAttribute("venta", venta);
        model.addAttribute("listaDetalle", ventaServicio.listarDetalle(id));
        return "views/ventas/detalle_venta";
    }
}