/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arboles;

import java.util.*;

/**
 *
 * @author Gino
 */
public class NodoMVias<K, V> {

    private List<K> listasK;
    private List<V> listasV;
    private List<NodoMVias<K, V>> listasHijos;

    //constructor
    public NodoMVias(int orden) {
        listasK = new LinkedList<>();
        listasV = new LinkedList<>();
        listasHijos = new LinkedList<>();

        for (int i = 0; i < orden - 1; i++) {
            this.listasK.add((K) datoVacio());
            this.listasV.add((V) datoVacio());
            this.listasHijos.add(nodoVacio());
        }
        this.listasHijos.add(nodoVacio());
    }

    public NodoMVias(int orden, K primerClave, V primerValor) {
        this(orden);//construye la clase
        this.listasK.set(0, primerClave);
        this.listasV.set(0, primerValor);
    }

    public static NodoMVias nodoVacio() {
        return null;
    }

    public static Object datoVacio() {
        return null;
    }

    public static boolean esNodoVacio(NodoMVias nodo) {
        return nodo == NodoMVias.nodoVacio();
    }

    //-----------------------------------------SET
    public void setValor(int posicion, V valor) {
        this.listasV.set(posicion, valor);
    }

    public void setClave(int posicion, K clave) {
        this.listasK.set(posicion, clave);
    }
 
    public void setHijo(int posicion, NodoMVias nodo){
    this.listasHijos.set(posicion, nodo);
    }
    //-----------------------------------------GET
    public V getValor(int posicion) {
        return this.listasV.get(posicion);
    }

    public K getClave(int posicion) {
        return this.listasK.get(posicion);
    }
    
    public NodoMVias getHijo(int posicion){
    return this.listasHijos.get(posicion);
    }
    //------------------------------
    
    public boolean esHijoVacio(int posicion) {
        return NodoMVias.esNodoVacio(this.listasHijos.get(posicion));
    }

    public boolean esClaveVacia(int posicion) {
        return NodoMVias.datoVacio() == this.listasK.get(posicion);
    }

    public boolean esHoja() {
        for (int i = 0; i < this.listasHijos.size(); i++) {
            if (!this.esHijoVacio(i)) {
                return false;
            }
        }
        return true;
    }

    public boolean estanClavesLlenas() {
        for (int i = 0; i < this.listasK.size(); i++) {
            if (this.esClaveVacia(i)) {
                return false;
            }
        }
        return true;
    }

    public int cantidadHijosNoVacios() {
       int cantidadHijosNoVacios=0;
       for(int i=0;i<this.listasHijos.size();i++){
           if(!this.esHijoVacio(i)){
               cantidadHijosNoVacios++;
           }           
       }
    return cantidadHijosNoVacios;
    }
    
    public int cantidadClavesNoVacios() {
       int cantidadClavesNoVacios=0;
       for(int i=0;i<this.listasK.size();i++){
           if(!this.esClaveVacia(i)){
               cantidadClavesNoVacios++;
           }           
       }
    return cantidadClavesNoVacios;
    }
    
    public int cantidadHijosVacios(){
    return this.listasHijos.size() - this.cantidadHijosNoVacios();
    }
}
