package uts.edu.java.eldesvare.modelo;

import java.util.ArrayList;
import java.util.List;

public class VentaForm {

    private Integer cedulaCliente;
    private List<LineaVenta> lineas = new ArrayList<>();

    public VentaForm() {
    }

    public Integer getCedulaCliente() { return cedulaCliente; }
    public void setCedulaCliente(Integer cedulaCliente) { this.cedulaCliente = cedulaCliente; }
    public List<LineaVenta> getLineas() { return lineas; }
    public void setLineas(List<LineaVenta> lineas) { this.lineas = lineas; }
}