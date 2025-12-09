package mx.com.ubam.dulces.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "dulces")
public class Dulces {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idDulce;

    @Column(nullable = false, unique = true)
    private String nombreDulce;

    @Column(nullable = false)
    private String marca;

    @Column(nullable = false)
    private double precioUnitario;

    @Column(nullable = false)
    private int cantidad; // ✅ stock disponible

    public Dulces() {}

    public Dulces(String nombreDulce, String marca, double precioUnitario, int cantidad) {
        this.nombreDulce = nombreDulce;
        this.marca = marca;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
    }

    public Long getIdDulce() {
        return idDulce;
   }

    public String getNombreDulce() {
        return nombreDulce;
    }

    public void setNombreDulce(String nombreDulce) {
        this.nombreDulce = nombreDulce;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
