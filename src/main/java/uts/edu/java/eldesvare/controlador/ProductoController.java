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
import uts.edu.java.eldesvare.modelo.Producto;
import uts.edu.java.eldesvare.modelo.Proveedor;
import uts.edu.java.eldesvare.servicio.ICategoriaServicio;
import uts.edu.java.eldesvare.servicio.IProductoServicio;
import uts.edu.java.eldesvare.servicio.IProveedorServicio;

@Controller
@RequestMapping("/views/productos")
public class ProductoController {

    @Autowired
    private IProductoServicio productoServicio;

    @Autowired
    private ICategoriaServicio categoriaServicio;

    @Autowired
    private IProveedorServicio proveedorServicio;

    @GetMapping
    public String verIndex(Model model) {
        model.addAttribute("listaProductos", productoServicio.listar());
        return "views/productos/productos";
    }

    @GetMapping("/new")
    public String nuevo(Model model) {
        Producto producto = new Producto();
        producto.setCategoria(new Categoria());
        producto.setProveedor(new Proveedor());
        model.addAttribute("producto", producto);
        cargarCombos(model);
        return "views/productos/nuevo_producto";
    }

    @PostMapping("/save")
    public String guardar(@ModelAttribute Producto producto, Model model, RedirectAttributes ra) {
        if (productoServicio.existe(producto.getCodigo())) {
            model.addAttribute("mensaje", "Ya existe un producto con el código " + producto.getCodigo() + ".");
            model.addAttribute("tipoMensaje", "danger");
            cargarCombos(model);
            return "views/productos/nuevo_producto";
        }
        try {
            productoServicio.guardar(producto);
            ra.addFlashAttribute("mensaje", "Producto creado correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("mensaje", "No se pudo guardar el producto.");
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/productos";
    }

    @GetMapping("/edit/{codigo}")
    public String editar(@PathVariable("codigo") int codigo, Model model, RedirectAttributes ra) {
        Producto producto = productoServicio.buscarPorId(codigo);
        if (producto == null) {
            ra.addFlashAttribute("mensaje", "El producto no existe.");
            ra.addFlashAttribute("tipoMensaje", "danger");
            return "redirect:/views/productos";
        }
        model.addAttribute("producto", producto);
        cargarCombos(model);
        return "views/productos/editar_producto";
    }

    @PostMapping("/update")
    public String actualizar(@ModelAttribute Producto producto, RedirectAttributes ra) {
        try {
            productoServicio.guardar(producto);
            ra.addFlashAttribute("mensaje", "Producto actualizado correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("mensaje", "No se pudo actualizar el producto.");
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/productos";
    }

    @PostMapping("/delete/{codigo}")
    public String eliminar(@PathVariable("codigo") int codigo, RedirectAttributes ra) {
        try {
            productoServicio.eliminar(codigo);
            ra.addFlashAttribute("mensaje", "Producto eliminado correctamente.");
            ra.addFlashAttribute("tipoMensaje", "success");
        } catch (Exception e) {
            ra.addFlashAttribute("mensaje",
                    "No se pudo eliminar el producto (puede tener ventas registradas).");
            ra.addFlashAttribute("tipoMensaje", "danger");
        }
        return "redirect:/views/productos";
    }

    // Carga las listas para los combos de los formularios
    private void cargarCombos(Model model) {
        model.addAttribute("listaCategorias", categoriaServicio.listar());
        model.addAttribute("listaProveedores", proveedorServicio.listar());
    }
}