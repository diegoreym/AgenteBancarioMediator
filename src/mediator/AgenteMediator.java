/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mediator;

/**
 *
 * @author Diego Reymundo
 */
public interface AgenteMediator {
    //metodo que maneja toda la comunicacion de la interfaz
    void notificar(Object emisor, String evento);
}
