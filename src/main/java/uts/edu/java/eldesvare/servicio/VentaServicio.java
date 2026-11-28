package uts.edu.java.eldesvare.servicio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uts.edu.java.eldesvare.modelo.Cliente;
import uts.edu.java.eldesvare.modelo.DetalleVenta;
import uts.edu.java.eldesvare.modelo.LineaVenta;
import uts.edu.java.eldesvare.modelo.Producto;
import uts.edu.java.eldesvare.modelo.Usuario;
import uts.edu.java.eldesvare.modelo.Venta;
import uts.edu.java.eldesvare.modelo.VentaForm;
import uts.edu.java.eldesvare.repositorio.ClienteRepositorio;
import uts.edu.java.eldesvare.repositorio.DetalleVentaRepositorio;
import uts.edu.java.eldesvare.repositorio.ProductoRepositorio;
import uts.edu.java.eldesvare.repositorio.UsuarioRepositorio;
import uts.edu.java.eldesvare.repositorio.VentaRepositorio;
import uts.edu.java.eldesvare.modelo.DetalleVenta;

@Service
public class VentaServicio implements IVentaServicio {

    @Autowired
    private VentaRepositorio ventaRepositorio;

    @Autowired
    private DetalleVentaRepositorio detalleVentaRepositorio;

    @Autowired
    private ClienteRepositorio clienteRepositorio;

    @Autowired
    private ProductoRepositorio productoRepositorio;

    @Autowired
    private UsuarioRepositorio usuarioRepositorio;

    @Override
    @Transactional
    public String registrar(VentaForm form, String nombreUsuario) {

        // ---- 1. Validar todo ANTES de escribir algo ----
        if (form.getCedulaCliente() == null) {
            return "Seleccione un cliente.";
        }
        Cliente cliente = clienteRepositorio.findById(form.getCedulaCliente()).orElse(null);
        if (cliente == null) {
            return "El cliente seleccionado no existe.";
        }
        if (form.getLineas() == null || form.getLineas().isEmpty()) {
            return "Agregue al menos un producto a la venta.";
        }

        // Se suman las cantidades por producto (si un producto viniera repetido)
        Map<Integer, Integer> cantidadPorProducto = new LinkedHashMap<>();
        for (LineaVenta linea : form.getLineas()) {
            if (linea.getCodigoProducto() == null || linea.getCantidad() == null || linea.getCantidad() < 1) {
                return "Hay un producto con datos inválidos.";
            }
            cantidadPorProducto.merge(linea.getCodigoProducto(), linea.getCantidad(), Integer::sum);
        }

        for (Map.Entry<Integer, Integer> entrada : cantidadPorProducto.entrySet()) {
            Producto producto = productoRepositorio.findById(entrada.getKey()).orElse(null);
            if (producto == null) {
                return "El producto con código " + entrada.getKey() + " no existe.";
            }
            if (entrada.getValue() > producto.getStock()) {
                return "Stock insuficiente de " + producto.getNombre()
                        + " (disponible: " + producto.getStock() + ").";
            }
        }

        // ---- 2. Calcular y guardar (precio e IVA salen de la BD, no del navegador) ----
        Usuario usuario = usuarioRepositorio.findByNombreUsuario(nombreUsuario);
        List<DetalleVenta> detalles = new ArrayList<>();
        double valorVenta = 0;
        double ivaVenta = 0;

        for (Map.Entry<Integer, Integer> entrada : cantidadPorProducto.entrySet()) {
            Producto producto = productoRepositorio.findById(entrada.getKey()).get();
            int cantidad = entrada.getValue();

            double valor = redondear(producto.getPrecioVenta() * cantidad);
            double iva = redondear(valor * producto.getIva() / 100);

            DetalleVenta detalle = new DetalleVenta();
            detalle.setProducto(producto);
            detalle.setCantidad(cantidad);
            detalle.setValorVenta(valor);
            detalle.setValorIva(iva);
            detalle.setValorTotal(redondear(valor + iva));
            detalles.add(detalle);

            // Descuento de stock
            producto.setStock(producto.getStock() - cantidad);
            productoRepositorio.save(producto);

            valorVenta += valor;
            ivaVenta += iva;
        }

        Venta venta = new Venta();
        venta.setFecha(LocalDate.now());
        venta.setCliente(cliente);
        venta.setUsuario(usuario);
        venta.setValorVenta(redondear(valorVenta));
        venta.setIvaVenta(redondear(ivaVenta));
        venta.setTotalVenta(redondear(valorVenta + ivaVenta));
        ventaRepositorio.save(venta);

        for (DetalleVenta detalle : detalles) {
            detalle.setVenta(venta);
            detalleVentaRepositorio.save(detalle);
        }
        return null;
        
    }
    
    
    @Override
    public List<Venta> listar() {
        return ventaRepositorio.findAllByOrderByIdDesc();
    }

    @Override
    public Venta buscarPorId(int id) {
        return ventaRepositorio.findById(id).orElse(null);
    }

    @Override
    public List<DetalleVenta> listarDetalle(int idVenta) {
        return detalleVentaRepositorio.findByVentaId(idVenta);
    }
    
    

    // Redondea a 2 decimales
    private double redondear(double numero) {
        return Math.round(numero * 100.0) / 100.0;
    }
}