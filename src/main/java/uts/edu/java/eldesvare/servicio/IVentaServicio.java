package uts.edu.java.eldesvare.servicio;

import java.util.List;
import uts.edu.java.eldesvare.modelo.DetalleVenta;
import uts.edu.java.eldesvare.modelo.Venta;
import uts.edu.java.eldesvare.modelo.VentaForm;

public interface IVentaServicio {
    // Devuelve null si la venta se registró, o el mensaje de error
    String registrar(VentaForm form, String nombreUsuario);

    List<Venta> listar();
    Venta buscarPorId(int id);
    List<DetalleVenta> listarDetalle(int idVenta);
}