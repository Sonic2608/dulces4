package mx.com.ubam.dulces.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller; // Para Thymeleaf
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import mx.com.ubam.dulces.model.Dulces;
import mx.com.ubam.dulces.service.DulcesService;
import mx.com.ubam.dulces.repository.DetalleVentaRepository; // Repositorio de DetalleVenta

@Controller
@RequestMapping("/dulces/registrodulces")
public class DulcesController {

    @Autowired
    private DulcesService dulcesService;

    @Autowired
    private DetalleVentaRepository detalleVentaRepository; // Para obtener cantidad vendida

    // --------------------- REGISTRAR ---------------------
    @PostMapping("/registrar")
    public ResponseEntity<Dulces> registrar(@RequestBody Dulces dulces) {
        Dulces nuevo = dulcesService.registrarDulces(
                dulces.getNombreDulce(),
                dulces.getMarca(),
                dulces.getPrecioUnitario(),
                dulces.getCantidad()
        );
        return ResponseEntity.ok(nuevo);
    }

    // --------------------- LISTAR (CON INVENTARIO CALCULADO) ---------------------
    @GetMapping("/listar")
    @ResponseBody
    public List<DulceInventario> listar() {
        List<Dulces> dulces = dulcesService.listarDulces();
        List<DulceInventario> inventario = new ArrayList<>();

        for (Dulces d : dulces) {
            // Obtenemos la cantidad vendida desde las ventas
            Integer vendidos = detalleVentaRepository.sumCantidadVendidaPorDulce(d.getIdDulce());
            if (vendidos == null) vendidos = 0;

            int existenciaActual = d.getCantidad();
            int existenciaInicial = existenciaActual + vendidos;

            inventario.add(new DulceInventario(
                    d.getIdDulce(),
                    d.getNombreDulce(),
                    d.getMarca(),
                    d.getPrecioUnitario(),
                    existenciaInicial,
                    vendidos,
                    existenciaActual
            ));
        }

        return inventario;
    }

    // --------------------- BUSCAR ---------------------
    @GetMapping("/buscar/id/{id}")
    public ResponseEntity<Dulces> buscar(@PathVariable Long id) {
        Dulces dulce = dulcesService.buscarPorId(id);
        if (dulce != null) {
            return ResponseEntity.ok(dulce);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping("/buscar/nombre/{nombre}")
    public ResponseEntity<Dulces> buscarPorNombre(@PathVariable String nombre) {
        Dulces dulce = dulcesService.buscarPorNombre(nombre);
        if (dulce != null) {
            return ResponseEntity.ok(dulce);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    // --------------------- ELIMINAR ---------------------
    @DeleteMapping("/eliminar/id/{id}")
    public ResponseEntity<String> eliminarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(dulcesService.eliminarPorId(id));
    }

    @DeleteMapping("/eliminar/nombre/{nombre}")
    public ResponseEntity<String> eliminarPorNombre(@PathVariable String nombre) {
        return ResponseEntity.ok(dulcesService.eliminarPorNombre(nombre));
    }

    // --------------------- MODIFICAR ---------------------
    @PutMapping("/modificar/{id}")
    public ResponseEntity<Dulces> modificar(@PathVariable Long id, @RequestBody Dulces dulces) {
        Dulces actualizado = dulcesService.modificarDulce(
                id,
                dulces.getNombreDulce(),
                dulces.getMarca(),
                dulces.getPrecioUnitario(),
                dulces.getCantidad()
        );

        if (actualizado != null) {
            return ResponseEntity.ok(actualizado);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    // --------------------- INVENTARIO PARA THYMELEAF ---------------------
    @GetMapping("/inventario")
    public String verInventario(Model model) {
        List<Dulces> dulces = dulcesService.listarDulces();
        List<DulceInventario> inventario = new ArrayList<>();

        for (Dulces d : dulces) {
            Integer vendidos = detalleVentaRepository.sumCantidadVendidaPorDulce(d.getIdDulce());
            if (vendidos == null) vendidos = 0;

            int existenciaActual = d.getCantidad();
            int existenciaInicial = existenciaActual + vendidos;

            inventario.add(new DulceInventario(
                    d.getIdDulce(),
                    d.getNombreDulce(),
                    d.getMarca(),
                    d.getPrecioUnitario(),
                    existenciaInicial,
                    vendidos,
                    existenciaActual
            ));
        }

        model.addAttribute("inventario", inventario);
        return "inventario"; // Thymeleaf
    }

    // --------------------- DTO para Inventario ---------------------
    public static class DulceInventario {
        private Long idDulce;
        private String nombreDulce;
        private String marca;
        private double precioUnitario;
        private int existenciaInicial;
        private int cantidadVendida;
        private int cantidad;

        public DulceInventario(Long idDulce, String nombreDulce, String marca, double precioUnitario,
                               int existenciaInicial, int cantidadVendida, int cantidad) {
            this.idDulce = idDulce;
            this.nombreDulce = nombreDulce;
            this.marca = marca;
            this.precioUnitario = precioUnitario;
            this.existenciaInicial = existenciaInicial;
            this.cantidadVendida = cantidadVendida;
            this.cantidad = cantidad;
        }

        // Getters
        public Long getIdDulce() { return idDulce; }
        public String getNombreDulce() { return nombreDulce; }
        public String getMarca() { return marca; }
        public double getPrecioUnitario() { return precioUnitario; }
        public int getExistenciaInicial() { return existenciaInicial; }
        public int getCantidadVendida() { return cantidadVendida; }
        public int getCantidad() { return cantidad; }
    }
}
