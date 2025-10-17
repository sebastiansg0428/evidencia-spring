package com.example.demo.usuario;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Generated;
import org.antlr.v4.runtime.misc.NotNull;

@Entity
@Data
    public class usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
        private long id;
        @Column(unique = true)
        @NotBlank
        private String email;
        @NotBlank
        private String password;

}