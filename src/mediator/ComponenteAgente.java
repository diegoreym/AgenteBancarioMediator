/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package mediator;

/**
 *
 * @author Diego Reymundo
 */
public interface ComponenteAgente {
    //los componentes se conectaran con el agenteMediator a traves de
    // este metodo setMediator()
    void setMediator(AgenteMediator agenteMediator);
}
