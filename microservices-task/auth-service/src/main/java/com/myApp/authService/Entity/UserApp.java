package com.myApp.authService.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;


@Entity
@Table(name = "user_app")
@Getter @Setter
public class UserApp {

    @Column(name = "id")
    @Id
    private Long id;

    @Column(name = "role")
    private String role;

    @Column(name = "name")
    private String name;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "pwd")
    private String pwd;

    @Column(name = "email")
    private String email;

    @OneToMany(mappedBy = "userApp", fetch = FetchType.EAGER)
    @JsonIgnore
    Set<Authority> authorities;
}
