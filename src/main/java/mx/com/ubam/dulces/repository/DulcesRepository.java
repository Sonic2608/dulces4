package mx.com.ubam.dulces.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import mx.com.ubam.dulces.model.Dulces;

import java.util.List;
import java.util.Optional;


public interface DulcesRepository  extends JpaRepository <Dulces, Long> {
	Optional<Dulces> findByNombreDulce(String nombreDulce);

	void deleteByNombreDulce(String nombreDulce);

	List<Dulces> findByNombreDulceContainingIgnoreCase(String nombreDulce);
}