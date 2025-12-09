package mx.com.ubam.dulces.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.com.ubam.dulces.model.DetalleVenta;
import mx.com.ubam.dulces.model.Dulces;
import mx.com.ubam.dulces.model.Venta;
import mx.com.ubam.dulces.repository.DulcesRepository;
import mx.com.ubam.dulces.repository.VentaRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class VentaService {

    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private DulcesRepository dulcesRepository;

    public Venta generarVenta(Venta venta) {
        venta.setFecha(LocalDate.now());

        double totalVenta = 0;

        for (DetalleVenta d : venta.getDetalles()) {

            Dulces dulce = dulcesRepository.findById(d.getIdDulce())
                .orElseThrow(() ->
                    new RuntimeException("Producto con ID " + d.getIdDulce() + " no existe"));

            // 🔍 validar inventario
            if (dulce.getCantidad() < d.getCantidad()) {
                throw new RuntimeException(
                    "Inventario insuficiente de " + dulce.getNombreDulce() +
                    ", disponible: " + dulce.getCantidad()
                );
            }

            // 🔥 restar inventario
            dulce.setCantidad(dulce.getCantidad() - d.getCantidad());
            dulcesRepository.save(dulce);

            d.setNombreDulce(dulce.getNombreDulce());
            d.setPrecioUnitario(dulce.getPrecioUnitario());
            d.setTotal(d.getPrecioUnitario() * d.getCantidad());

            // enlazar detalle con venta
            d.setVenta(venta);

            totalVenta += d.getTotal();
        }

        venta.setTotal(totalVenta);
        return ventaRepository.save(venta);
    }

    public List<Venta> listarVentas() {
        return ventaRepository.findAll();
    }

    public Venta buscarVenta(Long id) {
        return ventaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Venta no encontrada"));
    }

	public Venta buscarPorId(Long idVenta) {
		// TODO Auto-generated method stub
		return null;
	}
}
