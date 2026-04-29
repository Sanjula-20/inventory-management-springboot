package com.inventory.user;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userId;
    private String userName;
    private String password;
    private String role;
    private String email;
    private String phoneNumber;
    private String department;
    private String lastLogin;
    private String accountStatus;
    private String createdDate;
}
