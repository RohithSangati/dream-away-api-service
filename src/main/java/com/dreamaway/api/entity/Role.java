package com.dreamaway.api.entity;

import com.dreamaway.api.enums.RoleName;
import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(unique = true, length = 20)
    private RoleName name;

}
