package contacto.cafeteria.santacarla.controller;


import contacto.cafeteria.santacarla.model.Contacto;
import contacto.cafeteria.santacarla.repository.ContactoRepository;
import contacto.cafeteria.santacarla.service.ContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/v2.0/contactoCafeteria")
public class ContactoController {

    @Autowired
    private ContactoService contactoService;

    @GetMapping
    public ResponseEntity<List<Contacto>> ListarContactos() {
        List<Contacto>contactos = contactoService.findAll();
        if (contactos.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(contactos);
    }

    @PostMapping
    public ResponseEntity<Contacto> guardar(@RequestBody Contacto contacto) {
        Contacto NuevoMensaje = contactoService.save(contacto);
        return ResponseEntity.status(HttpStatus.CREATED).body(NuevoMensaje);

    }

    /**@PutMapping
    public ResponseEntity<Contacto> updateContacto(@RequestBody Contacto contacto) {
    }**/

    @DeleteMapping
    public ResponseEntity<Contacto> eliminar(@PathVariable Integer id_contacto) {
        try {
            contactoService.deleteById(id_contacto);
            return ResponseEntity.noContent().build();
        }catch (Exception e){
            return ResponseEntity.notFound().build();
        }

    }
}

