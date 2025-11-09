package com.dbproject.db.Entity;

import jakarta.persistence.*;
import java.util.Date;
import lombok.Data; // Importa la anotación @Data de Lombok
import lombok.NoArgsConstructor; // Importa @NoArgsConstructor
import lombok.AllArgsConstructor; // Importa @AllArgsConstructor (opcional, pero útil)

@Entity
@Table(name = "USUARIO")
@Data // Genera automáticamente getters, setters, equals, hashCode y toString
@NoArgsConstructor // Genera un constructor sin argumentos (necesario para JPA)
@AllArgsConstructor // Genera un constructor con todos los argumentos (opcional)
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_USUARIO")
    private Long idUsuario;

    @Column(name = "ID_ROLE", nullable = false)
    private Integer idRole;

    @Column(name = "NOMBRE", nullable = false, length = 100)
    private String nombre;

    @Column(name = "APELLIDO", nullable = false, length = 100)
    private String apellido;

    @Column(name = "EMAIL", nullable = false, unique = true, length = 200)
    private String email;

    @Column(name = "TELEFONO", length = 20)
    private String telefono;

    @Column(name = "DIRECCION", length = 255)
    private String direccion;

    @Column(name = "FECHA_NACIMIENTO")
    @Temporal(TemporalType.DATE)
    private Date fechaNacimiento;

    @Column(name = "TIPO_USUARIO", length = 50)
    private String tipoUsuario;

    @Column(name = "FECHA_REGISTRO")
    @Temporal(TemporalType.DATE)
    private Date fechaRegistro;

    // Nuevo campo: PASSWORD (coincide con la columna en la BD)
    @Column(name = "PASSWORD", length = 50)
    private String password;

    // Con @Data, @NoArgsConstructor y @AllArgsConstructor, no necesitas escribir
    // manualmente los getters, setters, constructores ni toString().
    // Lombok los genera en tiempo de compilación.
}