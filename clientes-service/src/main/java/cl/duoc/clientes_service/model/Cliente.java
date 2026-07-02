package cl.duoc.clientes_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotBlank(message = "El campo nombre no puede estar vacio")
    @Column(unique = true, nullable = false)
    private String rut;

    @NotBlank(message = "El campo nombre no puede estar vacio")
    @Column(nullable = false)
    @Size(min = 3, max = 50)
    private String nombre;

    @NotBlank(message = "El campo apellido no puede estar vacio")
    @Column(nullable = false)
    @Size(min = 3, max = 50)
    private String apellido;

    @NotNull(message = "El campo fecha no puede estar vacio")
    @Column(nullable = false)
    private LocalDate fechaNacimiento;


    @NotNull(message = "El campo login no puede estar vacio")
    @Column(nullable = false)
    private Long login; //id del login
}
