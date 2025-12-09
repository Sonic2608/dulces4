package mx.com.ubam.dulces.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import mx.com.ubam.dulces.model.DetalleVenta;
import mx.com.ubam.dulces.service.DetalleVentaService;

@RestController
@RequestMapping("/detalle-venta")
@CrossOrigin(origins = "*")
public class DetalleVentaController {

    @Autowired
    private DetalleVentaService detalleVentaService;

    // 📋 Listar todos los detalles
    @GetMapping("/listar")
    public List<DetalleVenta> listarDetalles() {
        return detalleVentaService.listarDetalles();
    }

    // 🔍 Buscar detalle por ID
    @GetMapping("/buscar/{id}")
    public DetalleVenta buscarDetalle(@PathVariable Long id) {
        return detalleVentaService.buscarDetalle(id);
    }

    // 🧾 Ver detalle de una venta por folio
    @GetMapping("/venta/{idVenta}")
    public List<DetalleVenta> detallesPorVenta(@PathVariable Long idVenta) {
        return detalleVentaService.listarPorVenta(idVenta);
    }
}
