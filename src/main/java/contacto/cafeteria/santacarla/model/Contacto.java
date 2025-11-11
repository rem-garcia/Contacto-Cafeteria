package contacto.cafeteria.santacarla.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table (name= "contacto")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Contacto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_contacto;

    @Column (nullable = false, length = 30)
    private String nombre;
    @Column (nullable = false, length = 30)
    private String apellido;
    @Column (nullable = false, length = 30)
    private String correo;
    @Column (nullable = false, length = 12)
    private String telefono;
    @Column (nullable = false, length = 255)
    private String mensaje;

}
