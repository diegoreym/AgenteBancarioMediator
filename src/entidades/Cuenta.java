/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author Diego Reymundo
 */
public class Cuenta {
    private String numeroCuenta;
    private String nombreTitular;
    private double saldo;

    public Cuenta(String numeroCuenta, String nombreTitular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.nombreTitular = nombreTitular;
        this.saldo = saldoInicial;
    }
    
    public void setSaldo(double saldo){
        this.saldo = saldo;
    }
    
    public double getSaldo() {
        return saldo;
    }
    
    public void setNumeroCuenta(String numeroCuenta){
        this.numeroCuenta = numeroCuenta;
    }
    
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
    
    public void setNombreTitular(String nombreTitular){
        this.nombreTitular = nombreTitular;
    }
    
    public String getNombreTitular() {
        return nombreTitular;
    }

    
}
