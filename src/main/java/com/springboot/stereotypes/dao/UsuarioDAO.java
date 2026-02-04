package com.springboot.stereotypes.dao;

import com.springboot.stereotypes.ds.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioDAO {
    private final Usuario usuario;

    public UsuarioDAO(Usuario usuario) {
        this.usuario = usuario;
    }

    public void insertarUsuario() {
        usuario.setNombre("Jhan");
        usuario.setApellido("Caicedo");
        usuario.setEmail("jhan4556@gmail.com");
        System.out.println("Insertando usuario" +  usuario);
    }
}
