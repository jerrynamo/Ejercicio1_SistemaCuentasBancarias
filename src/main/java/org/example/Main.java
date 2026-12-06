package org.example;

import org.example.excepciones.MontoInvalidoException;
import org.example.excepciones.SaldoInsuicienteException;

public class Main {
    public static void main(String[] args) {
        CuentaAhorros ahorros;
        CuentaCorriente corriente;

        try{
            ahorros = new CuentaAhorros("1234","Carlos",200);
            corriente = new CuentaCorriente("5678","Juan",1000);

            System.out.println(" === CUENTA DE AHORROS === ");
            ahorros.depositar(300);
            ahorros.retirar(450);

            System.out.println("\n === CUENTA CORRIENTE ===");
            corriente.retirar(1200);
            corriente.transferir(300,"9876");

            System.out.println("\n === SALDOS FINALES ===");
            System.out.println("Cuenta ahorros: "+ahorros.consultarSaldo());
            System.out.println("Cuenta corriente: "+corriente.consultarSaldo());

        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
            return;
        }catch (MontoInvalidoException e){
            System.out.println(e.getMessage());
            return;
        }catch (SaldoInsuicienteException e){
            System.out.println(e.getMessage());
            return;
        }

        System.out.println("\n === PRUEBAS DE EXCEPCIONES === ");

        try {
            CuentaAhorros cuentaInvalida = new CuentaAhorros("1111","   ",200);
        }catch (IllegalArgumentException e){
            System.out.println("[IllegalArgumentException] "+e.getMessage());
        }

        try{
            CuentaCorriente cuentaInvalida = new CuentaCorriente("12AB","Jerry",500);
        }catch (IllegalArgumentException e){
            System.out.println("[IllegalArgumentException] "+e.getMessage());
        }

        try{
            ahorros.depositar(-50);
        }catch (MontoInvalidoException e){
            System.out.println("[MontoInvalidoException] "+e.getMessage());
        }

        try {
            ahorros.retirar(1000);
        }catch (SaldoInsuicienteException e){
            System.out.println("[SaldoInsuficienteException] "+e.getMessage());
        }finally {
            System.out.println("Saldo ahorros sin cambios: $"+ahorros.consultarSaldo());
        }

        try {
            corriente.retirar(1);
        }catch (SaldoInsuicienteException e ){
            System.out.println("[SaldoInsuficienteException] "+e.getMessage());
        }

        try {
            corriente.transferir(10,"5678");
        }catch (IllegalArgumentException e){
            System.out.println("[IllegalArgumentException] "+e.getMessage());
        }catch (SaldoInsuicienteException e){
            System.out.println("[SaldoInsuficienteException] "+e.getMessage());
        }

        System.out.println("Fin del programa");
    }
}