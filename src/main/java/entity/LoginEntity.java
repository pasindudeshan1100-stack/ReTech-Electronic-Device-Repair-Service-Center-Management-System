package entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Login")
public class LoginEntity {
    @Id
    private  Integer userId;
    private  String userName;
    private String password;

}
