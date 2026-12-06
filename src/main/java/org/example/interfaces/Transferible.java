package org.example.interfaces;

import org.example.excepciones.SaldoInsuicienteException;

public interface Transferible {
    void transferir(double monto, String cuentaDestino) throws SaldoInsuicienteException;
}
