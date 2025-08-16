/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arboles;

/**
 *
 * @author Gino
 */
public class AVL<K extends Comparable<K>, V> extends ArbolBinarioBusqueda<K, V> {

    private static final byte DiferenciaMaxima = 1;

    public void insertar(K claveInsertar, V valorInsertar) throws NullPointerException {
        if (claveInsertar == null) {
            throw new NullPointerException("Error: clave nula");
        }
        if (valorInsertar == null) {
            throw new NullPointerException("Error: valor nula");
        }
        this.raiz = this.insertar(raiz, claveInsertar, valorInsertar);
    }
//------------------------------------------------------------------------------INSERTAR
    private NodoBinario<K, V> insertar(NodoBinario<K, V> nodoActual, K claveInsertar, V valorInsertar) {
        if (NodoBinario.esNodoVacio(nodoActual)) {
            NodoBinario< K, V> nuevo = new NodoBinario<K, V>(claveInsertar, valorInsertar);
            return nuevo;
        }

        K claveActual = nodoActual.getClave();
        //bajo por izquierda recursivamente
        if (claveInsertar.compareTo(claveActual) < 0) {
            NodoBinario<K, V> supuestoNodoI = insertar(nodoActual.getHijoIzquierdo(), claveInsertar, valorInsertar);
            nodoActual.setHijoIzquierdo(supuestoNodoI);
            return balancear(nodoActual);
        }
        //bajo por derecha recursivamente
        if (claveInsertar.compareTo(claveActual) > 0) {
            NodoBinario<K, V> supuestoNodoD = insertar(nodoActual.getHijoDerecho(), claveInsertar, valorInsertar);
            nodoActual.setHijoDerecho(supuestoNodoD);
            return nodoActual;
        }

        nodoActual.setValor(valorInsertar);
        return balancear(nodoActual);
    }
//--------------------------------------------------------------------------------BALANCEAR
    private NodoBinario<K, V> balancear(NodoBinario<K, V> nodoActual) {
        int alturaIzquierda = this.altura(nodoActual.getHijoIzquierdo());
        int alturaDerecha = this.altura(nodoActual.getHijoDerecho());
        int diferencia = alturaIzquierda - alturaDerecha;
        if (diferencia > DiferenciaMaxima) {
            //es mas larga la rama izquierda por tanto rotacion a derecha
            //bajo aun nodo por la rama mas larga(hijo izquierdo) y calcular la altura
            NodoBinario<K, V> nodoHijoIzquierdo = nodoActual.getHijoIzquierdo();
            int alturaIz = altura(nodoHijoIzquierdo.getHijoIzquierdo());
            int alturaDer = altura(nodoHijoIzquierdo.getHijoDerecho());
            if (alturaDer > alturaIz) {
                return rotacionDobleDerecha(nodoActual);
            }
            return rotacionSimpleDerecha(nodoActual);
        } else if (diferencia < -DiferenciaMaxima) {
            //es mas larga la rama derecha por tanto rotacion a izquierda
            //bajo aun nodo por la rama mas larga(hijo derecho) y calcular la altura
            NodoBinario<K, V> nodoHijoDerecho = nodoActual.getHijoDerecho();
            int alturaI = altura(nodoHijoDerecho.getHijoIzquierdo());
            int alturaD = altura(nodoHijoDerecho.getHijoDerecho());
            if (alturaI > alturaD) {
                return rotacionDobleIzquierda(nodoActual);
            }
            return rotacionSimpleIzquierda(nodoActual);
        }
        return nodoActual;

    }

    private NodoBinario<K, V> rotacionSimpleIzquierda(NodoBinario<K, V> nodoActual) {
        //paso 0 determinar el nodo a rotar(hijo derecho del nodo actual)
        NodoBinario<K, V> nodoARotar = nodoActual.getHijoDerecho();
        //paso 1 el hijo derecho del nodoactual apunta al hijo izquierdo del nodo a rotar
        nodoActual.setHijoDerecho(nodoARotar.getHijoIzquierdo());
        // poner como hijo derecho del nodo el hijo izquierdo del nodo a rotar
        //paso 2 el hijo izquierdo del nodo a rotar apunta al nodo actual y retorna el nodo a rotar
        nodoARotar.setHijoIzquierdo(nodoActual);
        return nodoARotar;
    }

    private NodoBinario<K, V> rotacionSimpleDerecha(NodoBinario<K, V> nodoActual) {       
        NodoBinario<K, V> nodoARotar = nodoActual.getHijoIzquierdo();       
        nodoActual.setHijoIzquierdo(nodoARotar.getHijoDerecho());       
        nodoARotar.setHijoDerecho(nodoActual);
        return nodoARotar;
        //metodo revisado dsf
    }

    private NodoBinario<K, V> rotacionDobleIzquierda(NodoBinario<K, V> nodoActual) {
        //encadena dos rotaciones simples a la izquierda
        NodoBinario<K, V> primerNodoQueRota = rotacionSimpleDerecha(nodoActual.getHijoDerecho());
        nodoActual.setHijoDerecho(primerNodoQueRota);
        return rotacionSimpleIzquierda(nodoActual);
    }

    private NodoBinario<K, V> rotacionDobleDerecha(NodoBinario<K, V> nodoActual) {
        //encadena dos rotaciones simples a la derecha
        NodoBinario<K, V> primerNodoQueRota = rotacionSimpleIzquierda(nodoActual.getHijoIzquierdo());
        nodoActual.setHijoIzquierdo(primerNodoQueRota);
        return this.rotacionSimpleDerecha(nodoActual);
        //metodo revisado
    }
    //--------------------------------------------------------------------------ELIMINAR
    public V eliminar(K claveEliminar) throws NullPointerException {
        if (claveEliminar == null) {
            throw new NullPointerException("Error: Clave nula");
        }
        V valor = this.buscar(claveEliminar);
        if (valor == null) {
            throw new NullPointerException("valor nulo");
        }
        this.raiz = eliminar(this.raiz, claveEliminar);
        return valor;
    }

    private NodoBinario<K, V> eliminar(NodoBinario<K, V> nodoActual, K claveEliminar) {
        K claveActual = nodoActual.getClave();
        if (claveEliminar.compareTo(claveActual) < 0) {
            NodoBinario<K, V> supuestoHijoIzquierdo = eliminar(nodoActual.getHijoIzquierdo(), claveEliminar);
            nodoActual.setHijoIzquierdo(supuestoHijoIzquierdo);
            return balancear(nodoActual);
        }
        if (claveEliminar.compareTo(claveActual) > 0) {
            NodoBinario<K, V> supuestoHijoDerecho = eliminar(nodoActual.getHijoDerecho(), claveEliminar);
            nodoActual.setHijoIzquierdo(supuestoHijoDerecho);
            return balancear(nodoActual);
        }

        //caso 1: si el nodo no tiene nodos hijos
        if (nodoActual.esHoja()) {
            return NodoBinario.nodoVacio();
        }
        //caso 2: si al menos tiene un nodo hijo
        // opcion A
        if (nodoActual.esHijoDerechoVacio() && !nodoActual.esHijoIzquierdoVacio()) {
            return balancear(nodoActual.getHijoIzquierdo());
        }
        //opcion B
        if (!nodoActual.esHijoDerechoVacio() && nodoActual.esHijoIzquierdoVacio()) {
            return balancear(nodoActual.getHijoDerecho());
        }
        //caso 3: si el nodo a elimianr tiene los dos hijos
        NodoBinario<K, V> nodoSucesor, supuestoHijoDerecho;
        nodoSucesor = ObtenerSucesorInOrden(nodoActual.getHijoDerecho());//obtengo el sucesor inorden
        supuestoHijoDerecho = this.eliminar(nodoActual.getHijoDerecho(), nodoSucesor.getClave());//mando a eliminar la clave del sucesor
        nodoActual.setHijoDerecho(supuestoHijoDerecho);
        nodoActual.setClave(nodoSucesor.getClave());
        nodoActual.setValor(nodoSucesor.getValor());
        return balancear(nodoActual);
    }

    protected NodoBinario<K, V> ObtenerSucesorInOrden(NodoBinario<K, V> nodoActual) {
        NodoBinario<K, V> nodoAnterior = NodoBinario.nodoVacio();
        while (!NodoBinario.esNodoVacio(nodoActual)) {
            nodoAnterior = nodoActual;
            nodoActual = nodoActual.getHijoIzquierdo();
        }
        return nodoAnterior;
    }

}
