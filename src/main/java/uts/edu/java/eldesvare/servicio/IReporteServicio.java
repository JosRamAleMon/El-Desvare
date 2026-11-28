package uts.edu.java.eldesvare.servicio;

import com.lowagie.text.DocumentException;
import java.io.OutputStream;

public interface IReporteServicio {
    void reporteClientes(OutputStream salida, String usuario) throws DocumentException;
    void reporteProveedores(OutputStream salida, String usuario) throws DocumentException;
    void reporteProductos(OutputStream salida, String usuario) throws DocumentException;
    void reporteStockBajo(OutputStream salida, String usuario) throws DocumentException;
    void reporteVentas(OutputStream salida, String usuario) throws DocumentException;
}