package uts.edu.java.eldesvare.modelo;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "venta")
public class Venta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name = "cedulaCliente")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "idUsuario")
    private Usuario usuario;

    private Double valorVenta;
    private Double ivaVenta;
    private Double totalVenta;

    public Venta() {
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public Double getValorVenta() { return valorVenta; }
    public void setValorVenta(Double valorVenta) { this.valorVenta = valorVenta; }
    public Double getIvaVenta() { return ivaVenta; }
    public void setIvaVenta(Double ivaVenta) { this.ivaVenta = ivaVenta; }
    public Double getTotalVenta() { return totalVenta; }
    public void setTotalVenta(Double totalVenta) { this.totalVenta = totalVenta; }
}