package uts.edu.java.eldesvare.controlador;

import com.lowagie.text.DocumentException;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import uts.edu.java.eldesvare.servicio.IReporteServicio;

@Controller
@RequestMapping("/views/reportes")
public class ReporteController {

    @Autowired
    private IReporteServicio reporteServicio;

    @GetMapping
    public String verIndex() {
        return "views/reportes/reportes";
    }

    // Cada método cambia el tipo de contenido de la respuesta a PDF y escribe el documento en ella
    // (la misma idea del ejercicio de descarga del corte 1)
    @GetMapping("/clientes")
    public void clientes(HttpServletResponse response, Authentication auth)
            throws IOException, DocumentException {
        prepararPdf(response, "clientes.pdf");
        reporteServicio.reporteClientes(response.getOutputStream(), auth.getName());
    }

    @GetMapping("/proveedores")
    public void proveedores(HttpServletResponse response, Authentication auth)
            throws IOException, DocumentException {
        prepararPdf(response, "proveedores.pdf");
        reporteServicio.reporteProveedores(response.getOutputStream(), auth.getName());
    }

    @GetMapping("/productos")
    public void productos(HttpServletResponse response, Authentication auth)
            throws IOException, DocumentException {
        prepararPdf(response, "productos.pdf");
        reporteServicio.reporteProductos(response.getOutputStream(), auth.getName());
    }

    @GetMapping("/stockbajo")
    public void stockBajo(HttpServletResponse response, Authentication auth)
            throws IOException, DocumentException {
        prepararPdf(response, "stock_bajo.pdf");
        reporteServicio.reporteStockBajo(response.getOutputStream(), auth.getName());
    }

    @GetMapping("/ventas")
    public void ventas(HttpServletResponse response, Authentication auth)
            throws IOException, DocumentException {
        prepararPdf(response, "ventas.pdf");
        reporteServicio.reporteVentas(response.getOutputStream(), auth.getName());
    }

    // "inline" hace que el navegador muestre el PDF en vez de descargarlo
    private void prepararPdf(HttpServletResponse response, String nombreArchivo) {
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "inline; filename=" + nombreArchivo);
    }
}