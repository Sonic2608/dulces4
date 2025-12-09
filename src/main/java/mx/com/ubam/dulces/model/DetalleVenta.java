package mx.com.ubam.dulces.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name = "detalle_venta")
public class DetalleVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_venta", nullable = false)
    @JsonBackReference
    private Venta venta;

    @Column(nullable = false)
    private Long idDulce;

    @Column(nullable = false)
    private String nombreDulce;

    @Column(nullable = false)
    private double precioUnitario;

    @Column(nullable = false)
    private int cantidad;

    @Column(nullable = false)
    private double total;

    public DetalleVenta() {}

    public Long getId() { return id; }

    public Venta getVenta() { return venta; }
    public void setVenta(Venta venta) { this.venta = venta; }

    public Long getIdDulce() { return idDulce; }
    public void setIdDulce(Long idDulce) { this.idDulce = idDulce; }

    public String getNombreDulce() { return nombreDulce; }
    public void setNombreDulce(String nombreDulce) { this.nombreDulce = nombreDulce; }

    public double getPrecioUnitario() { return precioUnitario; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
}
