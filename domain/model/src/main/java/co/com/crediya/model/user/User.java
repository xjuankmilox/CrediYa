package co.com.crediya.model.user;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
//import lombok.NoArgsConstructor;


@Getter
@Setter
//@NoArgsConstructor
@AllArgsConstructor
public class User {
    private Long id;
    private String firstName;
    private String lastName;
    private LocalDate birthDay;
    private String address;
    private int tel;
    private String email;
    private BigDecimal balance;
}
