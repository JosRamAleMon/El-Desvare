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
import uts.edu.java.eldesvare.modelo.VentaForm;
import uts.edu.java.eldesvare.servicio.IClienteServicio;
import uts.edu.java.eldesvare.servicio.IProductoServicio;
import uts.edu.java.eldesvare.servicio.IVentaServicio;

@Controller
@RequestMapping("/views/ventas/registrar")
public class RegistroVentaController {

    @Autowired
    private IVentaServicio ventaServicio;

    @Autowired
    private IClienteServicio clienteServicio;

    @Autowired
    private IProductoServicio productoServicio;

    @GetMapping
    public String formulario(Model model) {
        model.addAttribute("ventaForm", new VentaForm());
        cargarListas(model);
        return "views/ventas/registrar_venta";
    }

    @PostMapping("/save")
    public String guardar(@ModelAttribute VentaForm ventaForm, Authentication auth,
                          Model model, RedirectAttributes ra) {
        String error;
        try {
            // El vendedor es quien tiene la sesión iniciada, no un dato del formulario
            error = ventaServicio.registrar(ventaForm, auth.getName());
        } catch (Exception e) {
            error = "No se pudo registrar la venta.";
        }
        if (error != null) {
            model.addAttribute("mensaje", error);
            model.addAttribute("tipoMensaje", "danger");
            cargarListas(model);
            return "views/ventas/registrar_venta";
        }
        ra.addFlashAttribute("mensaje", "Venta registrada correctamente.");
        ra.addFlashAttribute("tipoMensaje", "success");
        return "redirect:/views/ventas";
    }

    private void cargarListas(Model model) {
        model.addAttribute("listaClientes", clienteServicio.listar());
        model.addAttribute("listaProductos", productoServicio.listar());
    }
}