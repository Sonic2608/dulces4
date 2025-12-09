package mx.com.ubam.dulces.model;

public class Inventario {
    private Long idDulce;
    private String nombreDulce;
    private String marca;
    private double precioUnitario;
    private int existenciaInicial;
    private int cantidadVendida;
    private int existenciaActual;

    public Inventario() {}

    public Inventario(Long idDulce, String nombreDulce, String marca, double precioUnitario,
                              int existenciaInicial, int cantidadVendida, int existenciaActual) {
        this.idDulce = idDulce;
        this.nombreDulce = nombreDulce;
        this.marca = marca;
        this.precioUnitario = precioUnitario;
        this.existenciaInicial = existenciaInicial;
        this.cantidadVendida = cantidadVendida;
        this.existenciaActual = existenciaActual;
    }

    // Getters y setters
    public Long getIdDulce() { return idDulce; }
    public String getNombreDulce() { return nombreDulce; }
    public String getMarca() { return marca; }
    public double getPrecioUnitario() { return precioUnitario; }
    public int getExistenciaInicial() { return existenciaInicial; }
    public int getCantidadVendida() { return cantidadVendida; }
    public int getExistenciaActual() { return existenciaActual; }

    public void setIdDulce(Long idDulce) { this.idDulce = idDulce; }
    public void setNombreDulce(String nombreDulce) { this.nombreDulce = nombreDulce; }
    public void setMarca(String marca) { this.marca = marca; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }
    public void setExistenciaInicial(int existenciaInicial) { this.existenciaInicial = existenciaInicial; }
    public void setCantidadVendida(int cantidadVendida) { this.cantidadVendida = cantidadVendida; }
    public void setExistenciaActual(int existenciaActual) { this.existenciaActual = existenciaActual; }
}
