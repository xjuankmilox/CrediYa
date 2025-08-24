package co.com.crediya.r2dbc;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Date;

@Entity
@Table(name="´user´")
@Getter
@RequiredArgsConstructor
public class UserEntity {
    @Id
    private String id;
    private String firstName;
    private String lastName;
    private Date birthDay;
    private String address;
    private int tel;
    private String email;
    private int balance;
}
