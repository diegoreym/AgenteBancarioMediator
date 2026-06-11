/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;
import entidades.*;
import java.util.*;
/**
 *
 * @author Diego Reymundo
 */
public class RepositorioCuentas {
    private List<Cuenta> listaCuentas;

    public RepositorioCuentas() {
        listaCuentas = new ArrayList<>();
        cargarDatosIniciales();
    }

    // inicializamos registros para probar el sistema
    private void cargarDatosIniciales() {
        listaCuentas.add(new Cuenta("11112222333344", "Ana Torres", 1500.50));
        listaCuentas.add(new Cuenta("55556666777788", "Carlos Ruiz", 320.00));
        listaCuentas.add(new Cuenta("99990000111122", "Luis Mendoza", 50.00));
    }

    public Cuenta buscarPorNumero(String numeroCuenta) {
        for (Cuenta cuenta : listaCuentas) {
            if (cuenta.getNumeroCuenta().equals(numeroCuenta)) {
                return cuenta; // Retorna la cuenta si la encuentra
            }
        }
        return null; // retorna null si el numero de cuenta no coincide con una existente
    }
}
