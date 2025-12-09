package mx.com.ubam.dulces.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mx.com.ubam.dulces.model.DetalleVenta;
import mx.com.ubam.dulces.repository.DetalleVentaRepository;

@Service
public class DetalleVentaService {

    @Autowired
    private DetalleVentaRepository detalleVentaRepository;

    // Listar todos los detalles
    public List<DetalleVenta> listarDetalles() {
        return detalleVentaRepository.findAll();
    }

    // Buscar detalle por ID
    public DetalleVenta buscarDetalle(Long id) {
        Optional<DetalleVenta> detalle = detalleVentaRepository.findById(id);
        if (detalle.isPresent()) {
            return detalle.get();
        } else {
            throw new RuntimeException("Detalle de venta no encontrado con ID: " + id);
        }
    }

    // Listar detalles por venta (folio)
    public List<DetalleVenta> listarPorVenta(Long idVenta) {
        return detalleVentaRepository.findByVenta_IdVenta(idVenta);
    }
}