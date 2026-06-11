/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mediator;
import javax.swing.*;
import logica.*;
import entidades.*;
import presentacion.*;
import java.awt.Color;

/**
 *
 * @author Diego Reymundo
 */
public class AgenteBancarioMediator implements AgenteMediator {
    //componentes visuales
    private FrmPrincipal pantalla;
    private JComboBox<String> cmbTipoOperacion;
    private JTextField txtNumeroCuenta;
    private JTextField txtMonto;
    private JButton btnEjecutar;
    
    // logica y entidad
    private Operaciones logica;
    private Cuenta cuenta;

    public AgenteBancarioMediator(FrmPrincipal pantalla, JComboBox<String> cmbTipoOperacion, 
                                  JTextField txtNumeroCuenta, JTextField txtMonto, JButton btnEjecutar) {
        this.pantalla = pantalla;
        this.cmbTipoOperacion = cmbTipoOperacion;
        this.txtNumeroCuenta = txtNumeroCuenta;
        this.txtMonto = txtMonto;
        this.btnEjecutar = btnEjecutar;
        this.logica = new Operaciones();
        
        bloquearPantallaInicial();
    }

    private void bloquearPantallaInicial() {
        txtNumeroCuenta.setEnabled(false);
        txtMonto.setEnabled(false);
        btnEjecutar.setEnabled(false);
    }

    @Override
    public void notificar(Object emisor, String evento) {
        
        // el usuario cambió la operación en el ComboBox
        if (evento.equals("CAMBIO_OPERACION")) {
            String operacion = (String) cmbTipoOperacion.getSelectedItem();
            
            if (operacion.equals("Ninguna")) {
                bloquearPantallaInicial();
                pantalla.mostrarMensaje("Seleccione una operación...", Color.BLACK);
                txtNumeroCuenta.setText("");
                txtMonto.setText("");
            } else {
                txtNumeroCuenta.setEnabled(true);
                txtMonto.setText("");
                txtMonto.setEnabled(false);
                btnEjecutar.setEnabled(false);
                pantalla.mostrarMensaje("Ingrese el número de cuenta (14 dígitos)", Color.BLUE);
            }
        }
        
        // el usuario está escribiendo el número de cuenta
        else if (evento.equals("TECLA_CUENTA")) {
            String cuentaDigitada = txtNumeroCuenta.getText();
            
            if (cuentaDigitada.length() == 14) {
                cuenta= logica.validarCuenta(cuentaDigitada);
                if (cuenta != null) {
                    pantalla.mostrarMensaje("Cuenta de " + cuenta.getNombreTitular() + " encontrada.", Color.BLACK); // verde oscuro
                    txtMonto.setEnabled(true);
                } else {
                    pantalla.mostrarMensaje("Error: La cuenta no existe.", Color.RED);
                    txtMonto.setEnabled(false);
                    btnEjecutar.setEnabled(false);
                }
            } else {
                txtMonto.setEnabled(false);
                btnEjecutar.setEnabled(false);
            }
        }
        
        // el usuario está escribiendo el monto
        else if (evento.equals("TECLA_MONTO")) {
            try {
                double monto = Double.parseDouble(txtMonto.getText());
                String operacion = (String) cmbTipoOperacion.getSelectedItem();
                
                if (operacion.equals(TipoOperacion.RETIRO) && monto > cuenta.getSaldo()) {
                    pantalla.mostrarMensaje("Error: Fondos insuficientes (Saldo: " + cuenta.getSaldo() + ")", Color.RED);
                    btnEjecutar.setEnabled(false);
                } else if (monto > 0 && monto <=1000) {
                    pantalla.mostrarMensaje("Monto válido. Listo para procesar.", Color.BLUE);
                    btnEjecutar.setEnabled(true);
                } else if (monto >1000){
                    pantalla.mostrarMensaje("El monto maximo permitido es S/ 1000", Color.RED);
                    btnEjecutar.setEnabled(false);
                }
            } catch (NumberFormatException e) {
                btnEjecutar.setEnabled(false);
            }
        }
        
        // cuando se ejecuta
        else if (evento.equals("CLIC_EJECUTAR")) {
            double monto = Double.parseDouble(txtMonto.getText());
            String operacion = (String) cmbTipoOperacion.getSelectedItem();
            
            if (operacion.equals(TipoOperacion.RETIRO)) {
                logica.procesarRetiro(cuenta, monto);
                pantalla.mostrarMensaje("Retiro exitoso. Nuevo saldo: " + cuenta.getSaldo(), Color.BLUE);
            } else if (operacion.equals(TipoOperacion.DEPOSITO)) {
                logica.procesarDeposito(cuenta, monto);
                pantalla.mostrarMensaje("Depósito exitoso. Nuevo saldo: " + cuenta.getSaldo(), Color.BLUE);
            }
            bloquearPantallaInicial();
            txtNumeroCuenta.setText("");
            txtMonto.setText("");
        }
    }
}
