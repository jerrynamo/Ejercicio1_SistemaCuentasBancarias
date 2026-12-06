package org.example;

import org.example.excepciones.MontoInvalidoException;
import org.example.excepciones.SaldoInsuicienteException;
import org.example.interfaces.OperacionesBancarias;

public class CuentaAhorros implements OperacionesBancarias {
    private String nuemeroCuenta;
    private String titular;
    private double saldo;
    private static final double SALDO_MIN_SIN_COMISION = 100;
    private static final double COMISION = 5;

    public CuentaAhorros(String nuemeroCuenta, String titular, double saldo) {
        setNuemeroCuenta(nuemeroCuenta);
        setTitular(titular);

        if(saldo < 0){
            throw new IllegalArgumentException("Saldo inicial no puede ser negativo: "+saldo);
        }

        this.saldo = saldo;
    }

    public String getNuemeroCuenta() {
        return nuemeroCuenta;
    }

    public void setNuemeroCuenta(String nuemeroCuenta) {
        if(nuemeroCuenta == null || !nuemeroCuenta.matches("\\d{4}")){
            throw new IllegalArgumentException("El numero de cuenta debe tener 4 digitos: "+ nuemeroCuenta);
        }
        this.nuemeroCuenta = nuemeroCuenta;

    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        if(titular == null || titular.isBlank()){
            throw new IllegalArgumentException("El titular no puede ser vacio.");
        }
        this.titular = titular;
    }

    private void validadMonto(double monto){
        if(monto <= 0){
            throw new MontoInvalidoException("El monto debe ser mayor a 0: "+monto);
        }
    }

    @Override
    public void depositar(double monto) {
        validadMonto(monto);
        saldo += monto;
        System.out.println("Deposito: $"+ monto + " - Saldo: $"+saldo);
    }

    @Override
    public void retirar(double monto) throws SaldoInsuicienteException {
        validadMonto(monto);
        double comision = 0;
        if(saldo - monto < SALDO_MIN_SIN_COMISION){
            comision = COMISION;
        }

        if(saldo-monto-comision < 0){
            throw new SaldoInsuicienteException("Saldo insuficiente cuenta ["+nuemeroCuenta+"]: saldo: $"+saldo+", se requiere $"+(monto+comision)+(comision>0? "(Incluye comision)" : ""));
        }
        saldo -= monto;
        System.out.println("Retiro: "+ monto + " - Saldo: $"+saldo);

        if(comision > 0){
            saldo -= comision;
            System.out.println("Comision aplicada: $"+comision + " - Saldo: $"+saldo);
        }
    }

    @Override
    public double consultarSaldo() {
        return saldo;
    }
}
