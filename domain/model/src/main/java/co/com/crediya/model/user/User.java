package co.com.crediya.model.user;
import lombok.*;

import java.util.Date;
//import lombok.NoArgsConstructor;


@Getter
@Setter
//@NoArgsConstructor
@AllArgsConstructor
public class User {
    private String id;
    private String firstName;
    private String lastName;
    private Date birthDay;
    private String address;
    private int tel;
    private String email;
    private int balance;
}
