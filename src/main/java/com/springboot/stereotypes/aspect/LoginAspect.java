package com.springboot.stereotypes.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoginAspect {

    @Before("execution(public void insertarUsuario())")
    public void validaAntesInsertarCliente(){
        System.out.println("Validando que el usuario este logueado");
        System.out.println("Aspect");
    }
}
