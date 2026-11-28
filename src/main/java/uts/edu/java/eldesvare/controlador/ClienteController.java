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
import uts.edu.java.eldesvare.modelo.Cliente;
import uts.edu.java.eldesvare.servicio.IClienteServicio;

@Controller
@RequestMapping("/views/clientes")
public class ClienteController {

    @Autowired
    private IClienteServicio clienteServicio;

    @GetMapping
    public String verIndex(Model model) {
        model.addAttribute("listaClientes", clienteServicio.listar());
        return "views/clientes/clientes";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "views/clientes/nuevo_cliente";
    }

    // Guarda un cliente NUEVO: si la cédula ya existe, vuelve al formulario con el aviso
    @PostMapping("/save")
    public String guardar(@ModelAttribute Cliente cliente, Model model, RedirectAttributes ra) {
        if (clienteServicio.existe(cliente.getCedula())) {
            model.addAttribute("mensaje", "Ya existe un cliente con la cédula " + cliente.getCedula() + ".");
            model.addAttribute("tipoMensaje", "danger");
            return "views/clientes/nuevo_cliente";
        }
        try {
            clienteServicio.guardar(cliente);
            ra.addFlashAttribute("mensaje", "Cliente creado correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("mensaje", "No se pudo guardar el cliente.");
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/clientes";
    }

    @GetMapping("/edit/{cedula}")
    public String editar(@PathVariable("cedula") int cedula, Model model, RedirectAttributes ra) {
        Cliente cliente = clienteServicio.buscarPorId(cedula);
        if (cliente == null) {
            ra.addFlashAttribute("mensaje", "El cliente no existe.");
            ra.addFlashAttribute("tipoMensaje", "danger");
            return "redirect:/views/clientes";
        }
        model.addAttribute("cliente", cliente);
        return "views/clientes/editar_cliente";
    }

    // Guarda los cambios de un cliente que YA existe
    @PostMapping("/update")
    public String actualizar(@ModelAttribute Cliente cliente, RedirectAttributes ra) {
        try {
            clienteServicio.guardar(cliente);
            ra.addFlashAttribute("mensaje", "Cliente actualizado correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("mensaje", "No se pudo actualizar el cliente.");
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/clientes";
    }

    @PostMapping("/delete/{cedula}")
    public String eliminar(@PathVariable("cedula") int cedula, RedirectAttributes ra) {
        try {
            clienteServicio.eliminar(cedula);
            ra.addFlashAttribute("mensaje", "Cliente eliminado correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("mensaje",
                    "No se pudo eliminar el cliente (puede tener ventas registradas).");
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/clientes";
    }
}