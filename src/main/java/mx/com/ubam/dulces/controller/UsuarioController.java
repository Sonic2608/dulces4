package mx.com.ubam.dulces.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import mx.com.ubam.dulces.model.Usuario;
import mx.com.ubam.dulces.service.*;

@RestController
@RequestMapping("/dulces/usuarios")
public class UsuarioController {
	 @Autowired
	    private UsuarioService usuarioService;

	    // Registramos usuario y se publica el servicio
	    @PostMapping("/registrar")
	    public Map<String, String> registrar(@RequestBody Usuario usuario) {
	        Usuario nuevo = usuarioService.registrarUsuario(usuario.getNombre(), usuario.getContrasena());
	        return Map.of(
	            "mensaje", "Usuario registrado correctamente",
	            "nombre", nuevo.getNombre(),
	            "id", nuevo.getId().toString()
	        );
	    }

	    // Iniciamos sesion y se publica el srvicio
	    @PostMapping("/login")
	    public ResponseEntity<Map<String, String>> login(@RequestBody Usuario usuario) {

	        boolean valido = usuarioService.verificarUsuario(
	                usuario.getNombre(),
	                usuario.getContrasena()
	        );

	        if (valido) {
	            return ResponseEntity.ok(
	                Map.of(
	                    "mensaje", "Inicio de sesión exitoso",
	                    "redirect", "/menu"
	                )
	            );
	        } else {
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                .body(Map.of("mensaje", "Usuario o contraseña incorrectos"));
	        }
	    }


	    // mostramos usuarios y se publica el servicio
	    @GetMapping("/listar")
	    public List<Usuario> listar() {
	        return usuarioService.listarUsuarios();
	    }
	    
	 
}
