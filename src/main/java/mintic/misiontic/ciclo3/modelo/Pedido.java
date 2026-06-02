package mintic.misiontic.ciclo3.modelo;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Table(name = "pedidos")
@Data
public class Pedido implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    private LocalDate fecha;

    private LocalDate fechaEnvio;
    private LocalDate fechaEntrega;

    @NotEmpty
    private String cliente;

    @NotEmpty
    private String proveedor;

    @NotNull
    @Positive
    private Double valor;

    @NotEmpty
    private String estado;

    @NotEmpty
    private String pais;

    @NotEmpty
    private String departamento;

    @NotEmpty
    private String ciudad;

    @NotEmpty
    private String nomenclaturaVivienda;

    private Double propina;
}