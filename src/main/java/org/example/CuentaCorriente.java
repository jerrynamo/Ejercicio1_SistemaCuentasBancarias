package org.example;

import org.example.excepciones.MontoInvalidoException;
import org.example.excepciones.SaldoInsuicienteException;
import org.example.interfaces.OperacionesBancarias;
import org.example.interfaces.Transferible;

public class CuentaCorriente implements OperacionesBancarias, Transferible {
    private String numeroCuenta;
    private String titular;
    private double saldo;
    private static final double SOBREIRO = 500;

    public CuentaCorriente(String numeroCuenta, String titular, double saldo) {
        setNumeroCuenta(numeroCuenta);
        setTitular(titular);
        if(saldo < 0 ){
            throw new IllegalArgumentException("Monto no puede ser menor a 0");
        }
        this.saldo = saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        if(numeroCuenta == null || !numeroCuenta.matches("\\d{4}")){
            throw new IllegalArgumentException("El numero de cuenta debe tener 4 digitos: "+ numeroCuenta);
        }
        this.numeroCuenta = numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        if(titular == null || titular.isBlank()){
            throw new IllegalArgumentException("El titular no puede estar vacio");
        }
        this.titular = titular;
    }

    @Override
    public void depositar(double monto) {
        validarMonto(monto);
        saldo += monto;
        System.out.println("Deposito: $" +monto + " - Saldo: $"+saldo);
    }

    @Override
    public void retirar(double monto) throws SaldoInsuicienteException {
        validarMonto(monto);
        if(saldo - monto < -SOBREIRO){
            throw new SaldoInsuicienteException("Sobreiro excedido en cuenta "+numeroCuenta + ": Saldo $"+ saldo + ", limite -$"+SOBREIRO);
        }

        saldo -= monto;
        System.out.println("Retiro: "+monto+ " - Saldo: $"+saldo+", limite -$"+SOBREIRO);
    }

    @Override
    public double consultarSaldo() {
        return saldo;
    }

    @Override
    public void transferir(double monto, String cuentaDestino) throws SaldoInsuicienteException {
        validarMonto(monto);
        if(cuentaDestino == null || !cuentaDestino.matches("\\d{4}")){
            throw new IllegalArgumentException("La cuenta destino debe tener 4 digitos: "+cuentaDestino);
        }

        if(numeroCuenta.equals(cuentaDestino)){
            throw new IllegalArgumentException("No se peude transerir a la misma cuenta");
        }

        if(saldo-monto < -SOBREIRO){
            throw new IllegalArgumentException("Sobregiro excedido, cuenta ["+numeroCuenta+"] saldo: "+saldo+", limite: -$"+SOBREIRO);
        }

        saldo -=monto;
        System.out.println("Tranferencia: $"+monto+" a cuenta: ["+cuentaDestino+"]"+" - Saldo: "+saldo);

    }

    private void validarMonto(double monto){
        if(monto <= 0){
            throw new MontoInvalidoException("El monto debe ser mayor que 0: "+monto);
        }
    }
}
