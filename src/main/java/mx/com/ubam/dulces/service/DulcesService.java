package mx.com.ubam.dulces.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import mx.com.ubam.dulces.model.Dulces;
import mx.com.ubam.dulces.repository.DulcesRepository;

@Service
public class DulcesService {

    @Autowired
    private DulcesRepository dulcesRepository;

    // Registrar dulce
    public Dulces registrarDulces(String nombre, String marca, double precio, int cantidad) {
        Dulces dulce = new Dulces(nombre, marca, precio, cantidad);
        return dulcesRepository.save(dulce);
    }

    // Listar todos los dulces
    public List<Dulces> listarDulces() {
        return dulcesRepository.findAll();
    }

    // Buscar por ID
    public Dulces buscarPorId(Long id) {
        return dulcesRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("No se encontró el dulce con ID: " + id));
    }

    // Buscar por nombre
    public Dulces buscarPorNombre(String nombreDulce) {
        return dulcesRepository.findByNombreDulce(nombreDulce)
            .orElseThrow(() -> new RuntimeException("No se encontró el dulce con nombre: " + nombreDulce));
    }

 // Eliminar por ID con mensaje
    public String eliminarPorId(Long id) {
        if (!dulcesRepository.existsById(id)) {
            return "No existe el dulce con ID: " + id; // Mensaje si no existe
        }
        dulcesRepository.deleteById(id);
        return "Dulce con ID " + id + " eliminado correctamente";
    }

    // Eliminar por nombre con mensaje
    public String eliminarPorNombre(String nombreDulce) {
        Dulces dulce = dulcesRepository.findByNombreDulce(nombreDulce).orElse(null);
        if (dulce == null) {
            return "No existe el dulce con nombre: " + nombreDulce; // Mensaje si no existe
        }
        dulcesRepository.delete(dulce);
        return "Dulce con nombre '" + nombreDulce + "' eliminado correctamente";
    }
    
    public Dulces modificarDulce(Long id, String nombreDulce, String marca, Double precioUnitario, Integer cantidad) {
        Dulces dulce = dulcesRepository.findById(id).orElse(null);
        if(dulce != null) {
            if(nombreDulce != null) dulce.setNombreDulce(nombreDulce);
            if(marca != null) dulce.setMarca(marca);
            if(cantidad != null) dulce.setCantidad(cantidad);
            return dulcesRepository.save(dulce);
        }
        return null;
    }

	public List<Dulces> obtenerInventarioCompleto() {
		// TODO Auto-generated method stub
		return null;
	}

}
