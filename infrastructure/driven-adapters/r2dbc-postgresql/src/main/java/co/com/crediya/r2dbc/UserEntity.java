package co.com.crediya.r2dbc;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDate;


@Table("usuario")
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {
    @Column("id_usuario")
    @Id
    private String id;
    @Column("nombre")
    private String firstName;
    @Column("apellido")
    private String lastName;
    @Column("fecha_nacimiento")
    private LocalDate birthDay;
    @Column("direccion")
    private String address;
    @Column("telefono")
    private String phone;
    @Column("correo_electronico")
    private String email;
    @Column("salario_base")
    private BigDecimal balance;
}
