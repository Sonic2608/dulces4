package mx.com.ubam.dulces.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import mx.com.ubam.dulces.model.Venta;
import mx.com.ubam.dulces.service.VentaService;

import java.util.List;

@Controller
@RequestMapping("dulces/ventas")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    // Generar venta (POST) - retorna JSON
    @PostMapping("/generar")
    @ResponseBody
    public Venta generarVenta(@RequestBody Venta venta) {
        return ventaService.generarVenta(venta);
    }

    // Listar ventas (GET) - retorna JSON
    @GetMapping("/listar")
    @ResponseBody
    public List<Venta> listarVentas() {
        return ventaService.listarVentas();
    }

    // Buscar venta por id - retorna JSON
    @GetMapping("/buscar/{id}")
    @ResponseBody
    public Venta buscarVenta(@PathVariable Long id) {
        return ventaService.buscarVenta(id);
    }

    // Página detalle de venta (Thymeleaf)
    @GetMapping("/detalleVenta")
    public String detalleVenta(@RequestParam(name = "idVenta", required = false) Long idVenta, Model model) {
        if (idVenta != null) {
            Venta venta = ventaService.buscarVenta(idVenta);
            model.addAttribute("venta", venta);
        }
        return "detalleVenta"; // nombre del template Thymeleaf
    }
}
