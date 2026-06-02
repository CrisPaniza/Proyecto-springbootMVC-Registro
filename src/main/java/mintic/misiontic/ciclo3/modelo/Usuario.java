package mintic.misiontic.ciclo3.modelo;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

@Entity
@Table(name= "usuarios")
@Data
public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @NotEmpty
    private String cedula;
    @NotEmpty
    private String clave;
    @NotEmpty
    private String nombre;
    @Email
    private String email;
}
