package mx.com.ubam.dulces.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import mx.com.ubam.dulces.model.Venta;

@Repository
public interface VentaRepository extends JpaRepository<Venta, Long> {
    // ✅ No necesitamos queries duplicadas aquí
}
