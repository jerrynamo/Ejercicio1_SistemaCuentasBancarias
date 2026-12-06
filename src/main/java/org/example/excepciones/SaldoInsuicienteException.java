package org.example.excepciones;

public class SaldoInsuicienteException extends Exception{
    public SaldoInsuicienteException(String mensaje){
        super(mensaje);
    }
}
