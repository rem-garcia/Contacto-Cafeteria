package contacto.cafeteria.santacarla.service;

import contacto.cafeteria.santacarla.model.Contacto;
import contacto.cafeteria.santacarla.repository.ContactoRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional

public class ContactoService {
    @Autowired
    private ContactoRepository contactoRepository;

    public List<Contacto> findAll() {
        return (List<Contacto>) contactoRepository.findAll();
    }
    public Contacto findById(Integer id) {
        return contactoRepository.findById(id).orElse(null);
    }
    public Contacto findByNombre(String nombre) {
        return contactoRepository.findByNombre(nombre);
    }
    public Contacto save(Contacto contacto) {
        return contactoRepository.save(contacto);
    }
    public void deleteById(Integer id) {
        contactoRepository.deleteById(id);
    }
}
