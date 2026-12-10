package com.gym.site.Database;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name="user_info")
@Data
@NoArgsConstructor

public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cid;
    private String name;
    private String email;
    private long phNumber;
    private String password;
    private LocalDate dob;

    public User(String name,String email,long phNumber,String password,LocalDate dob) {
        this.name=name;
        this.email = email;
        this.dob = dob;
        this.phNumber = phNumber;
        this.password = password;
    }

}
