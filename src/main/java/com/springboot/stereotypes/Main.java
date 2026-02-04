package com.springboot.stereotypes;


import com.springboot.stereotypes.dao.UsuarioDAO;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
        UsuarioDAO usuarioDAO = context.getBean(UsuarioDAO.class);
        usuarioDAO.insertarUsuario();
        context.close();
    }
}