package mx.com.ubam.dulces.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

import mx.com.ubam.dulces.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long>{
	 Optional<Usuario> findByNombre(String nombre);

}
