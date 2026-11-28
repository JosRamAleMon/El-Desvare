package uts.edu.java.eldesvare.modelo;

public class LineaVenta {

    private Integer codigoProducto;
    private Integer cantidad;

    public LineaVenta() {
    }

    public Integer getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(Integer codigoProducto) { this.codigoProducto = codigoProducto; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
}