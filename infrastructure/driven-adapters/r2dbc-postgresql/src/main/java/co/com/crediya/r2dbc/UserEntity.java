package co.com.crediya.r2dbc;


import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@EntityScan
@Table(name="usuario")
@Getter
@RequiredArgsConstructor
public class UserEntity {
    @Id
    private String id;
    private String firstName;
    private String lastName;
    private LocalDate birthDay;
    private String address;
    private String phone;
    private String email;
    private BigDecimal balance;
}
