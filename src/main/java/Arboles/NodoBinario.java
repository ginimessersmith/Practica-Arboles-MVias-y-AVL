/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arboles;

/**
 *
 * @author Gino
 */
public class NodoBinario<K, V> {

    private NodoBinario<K, V> hijoIzquierdo;
    private K clave;
    private V valor;
    private NodoBinario<K, V> hijoDerecho;

    public NodoBinario(){
    }
    
    public NodoBinario(K cl,V va){
        this.clave=cl;
        this.valor=va;
    }
    
    //SET
    public void setClave(K clav) {
        this.clave = clav;
    }

    public void setValor(V val) {
        this.valor = val;
    }

    public void setHijoIzquierdo(NodoBinario<K, V> hijoI) {
        this.hijoIzquierdo = hijoI;
    }

    public void setHijoDerecho(NodoBinario<K, V> hijoD) {
        this.hijoDerecho = hijoD;
    }

    //GET
    public K getClave() {
        return this.clave;
    }

    public V getValor() {
        return this.valor;
    }

    public NodoBinario<K, V> getHijoIzquierdo() {
        return this.hijoIzquierdo;
    }

    public NodoBinario<K, V> getHijoDerecho() {
        return this.hijoDerecho;
    }
    //otros metodos
    public static NodoBinario nodoVacio(){
    return null;
    }
    
    public static boolean esNodoVacio(NodoBinario unNodo){
        return unNodo==NodoBinario.nodoVacio();
    }
    
    public boolean esHijoIzquierdoVacio(){
    return NodoBinario.esNodoVacio(this.hijoIzquierdo);
    }
    
    public boolean esHijoDerechoVacio(){
    return NodoBinario.esNodoVacio(this.hijoDerecho);
    }
    
    public boolean esHoja(){
    return this.esHijoDerechoVacio() && this.esHijoIzquierdoVacio();
    }
    
    
}
