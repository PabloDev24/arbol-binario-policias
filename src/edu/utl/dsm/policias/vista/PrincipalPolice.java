/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.utl.dsm.policias.vista;

import edu.utl.dsm.policias.data.Data_police;
import edu.utl.dsm.policias.modelo.Police;
import java.io.IOException;
import java.util.Arrays;
import edu.utl.dsm.policias.modelo.ArbolBinario;
      

/**
 *
 * @author juanp
 */
public class PrincipalPolice {
    public static void main(String[] args) throws IOException {
        //instancia de Data_police
        Data_police datapolice = new Data_police();
        
        //instanciar el arbol
        ArbolBinario abbinario = new ArbolBinario();
        
        //Arreglo de police sin limite
         Police[] poli;
        
        poli = datapolice.getAll();  // Se le asigna el getAll al objeto local
        
        System.out.println("Imprimiendo orden de objetos original ordenado por Genero\n");
        System.out.println(Arrays.toString(poli)); //mostrar el arreglo con el tString()
        
        for (Police p : poli) {
            abbinario.insert(p); //Se instancia el metodo insert que nos va permitir insetar los objetos al arbol
        }
        System.out.println("----------------------------------------------------------");
        System.out.println("\nImprimiendo el arbol con los obj ordenados por edad\n");
        System.out.println("----------------------------------------------------------");

        System.out.println(abbinario.recorrerInorden()); //Ahora mostramos de manera ordenada los objetos conforme su edad, del menor al mayor
    }
    
    
}
