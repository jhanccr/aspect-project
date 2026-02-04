package com.springboot.stereotypes.ds;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ToString
public class Usuario {
    private String nombre;
    private String apellido;
    private String email;
}
