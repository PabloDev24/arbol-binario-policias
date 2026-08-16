/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.utl.dsm.policias.modelo;
import edu.utl.dsm.policias.modelo.Police;
/**
 *
 * @author juanp
 */
public class Nodo {
      /**
     * @return the nodoIzquierdo
     */
    public Nodo getNodoIzquierdo() {
        return nodoIzquierdo;
    }

    /**
     * @param nodoIzquierdo the nodoIzquierdo to set
     */
    public void setNodoIzquierdo(Nodo nodoIzquierdo) {
        this.nodoIzquierdo = nodoIzquierdo;
    }

    /**
     * @return the nodoDerecho
     */
    public Nodo getNodoDerecho() {
        return nodoDerecho;
    }

    /**
     * @param nodoDerecho the nodoDerecho to set
     */
    public void setNodoDerecho(Nodo nodoDerecho) {
        this.nodoDerecho = nodoDerecho;
    }

    /**
     * @return the elemento
     */
    public Police getElemento() {
        return elemento;
    }
    private Nodo nodoIzquierdo;
    private Nodo nodoDerecho;
    private Police  elemento;
    
    public Nodo(Police elemento){
      this.elemento=elemento;
    }
    
    
}
