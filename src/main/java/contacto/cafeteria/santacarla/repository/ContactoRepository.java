package contacto.cafeteria.santacarla.repository;

import contacto.cafeteria.santacarla.model.Contacto;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository

public interface ContactoRepository extends CrudRepository<Contacto, Integer> {
    Contacto findByNombre(String nombre);
}
