package mx.com.ubam.dulces.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import mx.com.ubam.dulces.model.DetalleVenta;

@Repository
public interface DetalleVentaRepository extends JpaRepository<DetalleVenta, Long> {

    List<DetalleVenta> findByVenta_IdVenta(Long idVenta);

    List<DetalleVenta> findAll();

    Optional<DetalleVenta> findById(Long id);

    @Query("SELECT SUM(d.cantidad) FROM DetalleVenta d WHERE d.idDulce = :idDulce")
    Integer sumCantidadVendidaPorDulce(@Param("idDulce") Long idDulce);
}
