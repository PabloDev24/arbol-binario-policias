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
public class ArbolBinario {
     public ArbolBinario(){
      raiz = null;
    }
    private void insertRecursivo(Nodo abb, Police elemento){
    if(elemento.getAge() < abb.getElemento().getAge()) //subarbol izquierdo
        if(abb.getNodoIzquierdo() == null)
            abb.setNodoIzquierdo(new Nodo(elemento));
        else // recorre el arbol izquierdo de manera recursiva
            insertRecursivo(abb.getNodoIzquierdo(), elemento);
    else if(elemento.getAge() >= abb.getElemento().getAge())// subarbol derecho
        
        if(abb.getNodoDerecho() == null)
            abb.setNodoDerecho(new Nodo(elemento));
        else
            insertRecursivo(abb.getNodoDerecho(), elemento);
    }
    
    public void insert(Police elemento){
     if(raiz == null)
         raiz = new Nodo(elemento);
     else
         insertRecursivo(raiz, elemento);
    }
    private Nodo raiz;
    private String recorrido;
    
    public String recorrerPreorden(){
        recorrido = "";
        preorden(raiz);
        return recorrido;
    }
    private void preorden(Nodo nodo){
        if(nodo == null)
            return;
        recorrido+=nodo.getElemento()+" ";//visita el nodo
        preorden(nodo.getNodoIzquierdo()); //recorre el subarbol izquierdo
        preorden(nodo.getNodoDerecho()); // recorre el subarbol derecho
    }
   
     public String recorrerInorden(){
        recorrido = "";
        inorden(raiz);
        return recorrido;
    }
    private void inorden(Nodo nodo){
        if(nodo == null)
            return;
        inorden(nodo.getNodoIzquierdo()); //recorre el subarbol izquierdo
        recorrido+=nodo.getElemento()+" ";//visita el nodo
        inorden(nodo.getNodoDerecho()); // recorre el subarbol derecho
    }
    
    public String recorrerPostorden(){
        recorrido = "";
        postorden(raiz);
        return recorrido;
    }
    private void postorden(Nodo nodo){
        if(nodo == null)
            return;
        postorden(nodo.getNodoIzquierdo()); //recorre el subarbol izquierdo
        postorden(nodo.getNodoDerecho()); // recorre el subarbol derecho
        recorrido+=nodo.getElemento()+" ";//visita el nodo
    }
}
