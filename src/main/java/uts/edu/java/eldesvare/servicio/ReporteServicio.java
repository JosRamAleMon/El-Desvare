package uts.edu.java.eldesvare.servicio;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import java.awt.Color;
import java.io.OutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import uts.edu.java.eldesvare.modelo.Cliente;
import uts.edu.java.eldesvare.modelo.DetalleVenta;
import uts.edu.java.eldesvare.modelo.Producto;
import uts.edu.java.eldesvare.modelo.Proveedor;
import uts.edu.java.eldesvare.modelo.Venta;

@Service
public class ReporteServicio implements IReporteServicio {

    // Un producto se considera de stock bajo si tiene esta cantidad o menos
    private static final int LIMITE_STOCK_BAJO = 30;

    private static final Locale COLOMBIA = new Locale("es", "CO");
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    @Autowired
    private IClienteServicio clienteServicio;

    @Autowired
    private IProveedorServicio proveedorServicio;

    @Autowired
    private IProductoServicio productoServicio;

    @Autowired
    private IVentaServicio ventaServicio;

    // ------------------------------------------------------------------ Clientes
    @Override
    public void reporteClientes(OutputStream salida, String usuario) throws DocumentException {
        Document documento = abrirDocumento(salida, "Listado de clientes", usuario, false);
        PdfPTable tabla = crearTabla(
                new String[] { "Cédula", "Nombre completo", "Teléfono", "Correo", "Dirección" },
                new float[] { 2f, 4f, 2.5f, 4f, 4f });

        List<Cliente> lista = clienteServicio.listar();
        for (Cliente c : lista) {
            agregarFila(tabla, String.valueOf(c.getCedula()), c.getNombreCompleto(),
                    c.getTelefono(), c.getCorreo(), c.getDireccion());
        }
        documento.add(tabla);
        documento.add(resumen("Total de clientes: " + lista.size()));
        documento.close();
    }

    // --------------------------------------------------------------- Proveedores
    @Override
    public void reporteProveedores(OutputStream salida, String usuario) throws DocumentException {
        Document documento = abrirDocumento(salida, "Listado de proveedores", usuario, false);
        PdfPTable tabla = crearTabla(
                new String[] { "NIT", "Nombre", "Ciudad", "Dirección", "Teléfono" },
                new float[] { 2.5f, 4.5f, 3f, 4f, 2.5f });

        List<Proveedor> lista = proveedorServicio.listar();
        for (Proveedor p : lista) {
            agregarFila(tabla, String.valueOf(p.getNit()), p.getNombre(),
                    p.getCiudad(), p.getDireccion(), p.getTelefono());
        }
        documento.add(tabla);
        documento.add(resumen("Total de proveedores: " + lista.size()));
        documento.close();
    }

    // ----------------------------------------------------------------- Productos
    @Override
    public void reporteProductos(OutputStream salida, String usuario) throws DocumentException {
        Document documento = abrirDocumento(salida, "Listado detallado de productos", usuario, true);
        PdfPTable tabla = crearTabla(
                new String[] { "Código", "Producto", "Categoría", "Proveedor",
                        "P. compra", "IVA %", "P. venta", "Stock" },
                new float[] { 1.5f, 4.5f, 3f, 4.5f, 2.5f, 1.8f, 2.5f, 1.5f });

        List<Producto> lista = productoServicio.listar();
        double valorInventario = 0;
        for (Producto p : lista) {
            agregarFila(tabla, String.valueOf(p.getCodigo()), p.getNombre(),
                    p.getCategoria().getNombre(), p.getProveedor().getNombre(),
                    dinero(p.getPrecioCompra()), dinero(p.getIva()),
                    dinero(p.getPrecioVenta()), String.valueOf(p.getStock()));
            valorInventario += p.getPrecioCompra() * p.getStock();
        }
        documento.add(tabla);
        documento.add(resumen("Total de productos: " + lista.size()));
        documento.add(resumen("Valor del inventario (a precio de compra): $" + dinero(valorInventario)));
        documento.close();
    }

    // ---------------------------------------------------------------- Stock bajo
    @Override
    public void reporteStockBajo(OutputStream salida, String usuario) throws DocumentException {
        Document documento = abrirDocumento(salida,
                "Productos con stock bajo (" + LIMITE_STOCK_BAJO + " unidades o menos)", usuario, false);

        List<Producto> lista = productoServicio.listarStockBajo(LIMITE_STOCK_BAJO);
        if (lista.isEmpty()) {
            documento.add(resumen("No hay productos con stock bajo."));
        } else {
            PdfPTable tabla = crearTabla(
                    new String[] { "Código", "Producto", "Categoría", "Proveedor", "Stock" },
                    new float[] { 1.5f, 4.5f, 3f, 4.5f, 1.5f });
            for (Producto p : lista) {
                agregarFila(tabla, String.valueOf(p.getCodigo()), p.getNombre(),
                        p.getCategoria().getNombre(), p.getProveedor().getNombre(),
                        String.valueOf(p.getStock()));
            }
            documento.add(tabla);
            documento.add(resumen("Productos por reponer: " + lista.size()));
        }
        documento.close();
    }

    // -------------------------------------------------------------------- Ventas
    @Override
    public void reporteVentas(OutputStream salida, String usuario) throws DocumentException {
        Document documento = abrirDocumento(salida, "Ventas detalladas", usuario, true);
        PdfPTable tabla = crearTabla(
                new String[] { "N.º", "Fecha", "Cliente", "Vendedor", "Producto",
                        "Cant.", "Valor", "IVA", "Total" },
                new float[] { 1.2f, 2.2f, 4f, 2.5f, 4.5f, 1.3f, 2.5f, 2.2f, 2.5f });

        List<Venta> ventas = ventaServicio.listar();
        double totalVendido = 0;
        for (Venta v : ventas) {
            boolean primera = true;
            for (DetalleVenta d : ventaServicio.listarDetalle(v.getId())) {
                // Los datos de la venta solo se escriben en la primera fila de cada venta
                agregarFila(tabla,
                        primera ? String.valueOf(v.getId()) : "",
                        primera ? v.getFecha().format(FORMATO_FECHA) : "",
                        primera ? v.getCliente().getNombreCompleto() : "",
                        primera ? v.getUsuario().getNombreUsuario() : "",
                        d.getProducto().getNombre(), String.valueOf(d.getCantidad()),
                        dinero(d.getValorVenta()), dinero(d.getValorIva()), dinero(d.getValorTotal()));
                primera = false;
            }
            totalVendido += v.getTotalVenta();
        }
        documento.add(tabla);
        documento.add(resumen("Total de ventas: " + ventas.size()));
        documento.add(resumen("Total vendido (con IVA): $" + dinero(totalVendido)));
        documento.close();
    }

    // ------------------------------------------------------------ Métodos de apoyo

    // Crea el documento y escribe el encabezado: nombre, título del reporte, usuario y fecha
    private Document abrirDocumento(OutputStream salida, String titulo, String usuario, boolean horizontal)
            throws DocumentException {
        Document documento = new Document(horizontal ? PageSize.A4.rotate() : PageSize.A4, 36, 36, 36, 36);
        PdfWriter.getInstance(documento, salida);
        documento.open();

        Paragraph marca = new Paragraph("EL DESVARE", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20));
        marca.setAlignment(Element.ALIGN_CENTER);
        documento.add(marca);

        Paragraph tituloReporte = new Paragraph(titulo, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14));
        tituloReporte.setAlignment(Element.ALIGN_CENTER);
        documento.add(tituloReporte);

        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        Paragraph datos = new Paragraph("Generado por: " + usuario + " - " + fecha,
                FontFactory.getFont(FontFactory.HELVETICA, 9));
        datos.setAlignment(Element.ALIGN_CENTER);
        datos.setSpacingAfter(12);
        documento.add(datos);
        return documento;
    }

    // Crea la tabla con su fila de encabezados (se repite en cada página)
    private PdfPTable crearTabla(String[] encabezados, float[] anchos) throws DocumentException {
        PdfPTable tabla = new PdfPTable(encabezados.length);
        tabla.setWidthPercentage(100);
        tabla.setWidths(anchos);
        Font fuente = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, Font.NORMAL, Color.WHITE);
        for (String encabezado : encabezados) {
            PdfPCell celda = new PdfPCell(new Phrase(encabezado, fuente));
            celda.setBackgroundColor(Color.DARK_GRAY);
            celda.setHorizontalAlignment(Element.ALIGN_CENTER);
            celda.setPadding(4);
            tabla.addCell(celda);
        }
        tabla.setHeaderRows(1);
        return tabla;
    }

    private void agregarFila(PdfPTable tabla, String... valores) {
        Font fuente = FontFactory.getFont(FontFactory.HELVETICA, 9);
        for (String valor : valores) {
            PdfPCell celda = new PdfPCell(new Phrase(valor == null ? "" : valor, fuente));
            celda.setPadding(3);
            tabla.addCell(celda);
        }
    }

    private Paragraph resumen(String texto) {
        Paragraph parrafo = new Paragraph(texto, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10));
        parrafo.setSpacingBefore(10);
        return parrafo;
    }

    // Formato colombiano: 21.900,00
    private String dinero(Double valor) {
        return String.format(COLOMBIA, "%,.2f", valor == null ? 0.0 : valor);
    }
}