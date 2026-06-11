/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;
import datos.*;
import entidades.*;
/**
 *
 * @author Usuario
 */
public class Operaciones {
    private RepositorioCuentas repositorio;

    public Operaciones() {
        this.repositorio = new RepositorioCuentas();
    }

    public Cuenta validarCuenta(String numeroCuenta) {
        // validamos la existencia de la cuenta y que tenga exactamente 14 caracteres
        if (numeroCuenta == null || numeroCuenta.length() != 14) {
            return null; // Formato inválido
        }
        // si el formato es correcto, buscamos en los datos
        return repositorio.buscarPorNumero(numeroCuenta);
    }

    public boolean procesarRetiro(Cuenta cuenta, double monto) {
        if (cuenta == null || monto <= 0) {
            return false;
        }
        if (cuenta.getSaldo() >= monto) {
            cuenta.setSaldo(cuenta.getSaldo() - monto); //actualizamos el saldo
            return true;
        }
        return false; // retorna falso si el fondo es insuficiente
    }

    public boolean procesarDeposito(Cuenta cuenta, double monto) {
        if (cuenta == null || monto <= 0) {
            return false;
        }
        cuenta.setSaldo(cuenta.getSaldo() + monto);
        return true;
    }
}
