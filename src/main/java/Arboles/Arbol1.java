/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arboles;

/**
 *
 * @author Gino
 */
public class Arbol1<K extends Comparable<K>, V> extends AVL<K,V> {
    
   public void insertar(K claveInsertar,V valorInsertar){
       if(claveInsertar==null){
       throw new NullPointerException("Error clave a insertar es nula");
       }
       
       if(valorInsertar==null){
           throw new NullPointerException("Error valor a insertar es nula");
       }
       
       if(NodoBinario.esNodoVacio(this.raiz)){
           NodoBinario<K,V> nuevoNodo = new NodoBinario<K,V>(claveInsertar,valorInsertar);
           this.raiz=nuevoNodo;
       }
   }
    
}
