package org.example.interfaces;

import org.example.excepciones.SaldoInsuicienteException;

public interface OperacionesBancarias {
    void depositar (double monto);
    void retirar (double monto) throws SaldoInsuicienteException;
    double consultarSaldo();
}
