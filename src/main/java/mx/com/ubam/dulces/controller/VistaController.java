package mx.com.ubam.dulces.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VistaController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/menu")
    public String menu() {
        return "menu";
    }

    @GetMapping("/alta")
    public String alta() {
        return "alta";
    }

    @GetMapping("/modificar")
    public String modificar() {
        return "modificar";
    }

    @GetMapping("/buscar")
    public String buscar() {
        return "buscar";
    }

    @GetMapping("/eliminar")
    public String eliminar() {
        return "eliminar";
    }

    @GetMapping("/venta")
    public String venta() {
        return "venta";
    }

    // ✅ RUTA QUE FALTABA
    @GetMapping("/usuarios")
    public String usuarios() {
        return "usuarios";
    }
}
