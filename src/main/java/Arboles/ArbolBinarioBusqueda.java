/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arboles;

/**
 *
 * @author Gino
 */
import java.util.*;

public class ArbolBinarioBusqueda<K extends Comparable<K>, V> implements IArbolBusqueda<K, V> {

    protected NodoBinario<K, V> raiz;

    @Override
    public void vaciarArbol() {
        this.raiz = (NodoBinario<K, V>) NodoBinario.nodoVacio();
    }

    @Override
    public boolean esArbolVacio() {
        return NodoBinario.esNodoVacio(raiz);
    }
//------------------------------------------------------------------------------INSERTAR

    @Override
    public void insertar(K claveInsertar, V valorInsertar) throws NullPointerException {
        if (claveInsertar == null) {
            throw new NullPointerException("clave nula");
        }
        if (valorInsertar == null) {
            throw new NullPointerException("valor nula");
        }
        if (this.esArbolVacio()) {
            this.raiz = new NodoBinario<K, V>(claveInsertar, valorInsertar);
            return;
        }
        NodoBinario<K, V> nodoActual = this.raiz;
        NodoBinario<K, V> nodoAnterior = NodoBinario.nodoVacio();
        NodoBinario<K, V> nodoInsertar = new NodoBinario<K, V>(claveInsertar, valorInsertar);
        while (!NodoBinario.esNodoVacio(nodoActual)) {
            K claveActual = nodoActual.getClave();
            nodoAnterior = nodoActual;
            if (claveInsertar.compareTo(claveActual) < 0) {
                nodoActual = nodoActual.getHijoIzquierdo();
            } else {
                if (claveInsertar.compareTo(claveActual) > 0) {
                    nodoActual = nodoActual.getHijoDerecho();
                } else {
                    nodoActual.setValor(valorInsertar);
                    return;
                }
            }
        }

        if (claveInsertar.compareTo(nodoAnterior.getClave()) < 0) {
            nodoAnterior.setHijoIzquierdo(nodoInsertar);

        } else {
            nodoAnterior.setHijoDerecho(nodoInsertar);
        }

    }

    @Override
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
            return nodoActual;
        }
        if (claveEliminar.compareTo(claveActual) > 0) {
            NodoBinario<K, V> supuestoHijoDerecho = eliminar(nodoActual.getHijoDerecho(), claveEliminar);
            nodoActual.setHijoIzquierdo(supuestoHijoDerecho);
            return nodoActual;
        }

        //caso 1: si el nodo no tiene nodos hijos
        if (nodoActual.esHoja()) {
            return NodoBinario.nodoVacio();
        }
        //caso 2: si al menos tiene un nodo hijo
        // opcion A
        if (nodoActual.esHijoDerechoVacio() && !nodoActual.esHijoIzquierdoVacio()) {
            return nodoActual.getHijoIzquierdo();
        }
        //opcion B
        if (!nodoActual.esHijoDerechoVacio() && nodoActual.esHijoIzquierdoVacio()) {
            return nodoActual.getHijoDerecho();
        }
        //caso 3: si el nodo a elimianr tiene los dos hijos
        NodoBinario<K, V> nodoSucesor, supuestoHijoDerecho;
        nodoSucesor = ObtenerSucesorInOrden(nodoActual.getHijoDerecho());//obtengo el sucesor inorden
        supuestoHijoDerecho = this.eliminar(nodoActual.getHijoDerecho(), nodoSucesor.getClave());//mando a eliminar la clave del sucesor
        nodoActual.setHijoDerecho(supuestoHijoDerecho);
        nodoActual.setClave(nodoSucesor.getClave());
        nodoActual.setValor(nodoSucesor.getValor());
        return nodoActual;
    }

    protected NodoBinario<K, V> ObtenerSucesorInOrden(NodoBinario<K, V> nodoActual) {
        NodoBinario<K, V> nodoAnterior = NodoBinario.nodoVacio();
        while (!NodoBinario.esNodoVacio(nodoActual)) {
            nodoAnterior = nodoActual;
            nodoActual = nodoActual.getHijoIzquierdo();
        }
        return nodoAnterior;
    }

//------------------------------------------------------------------------------BUSCAR CLAVE Y RETORNAR EL VALOR
    @Override
    public V buscar(K claveBuscar) throws NullPointerException {
        if (claveBuscar == null) {
            throw new NullPointerException("clave nula");
        }
        NodoBinario<K, V> nodoActual = this.raiz;
        while (!NodoBinario.esNodoVacio(nodoActual)) {
            K claveActual = nodoActual.getClave();

            if (claveActual.compareTo(claveBuscar) < 0) {
                nodoActual = nodoActual.getHijoIzquierdo();
            } else {
                if (claveActual.compareTo(claveBuscar) > 0) {
                    nodoActual = nodoActual.getHijoDerecho();
                } else {
                    return nodoActual.getValor();

                }
            }
        }
        return null;

    }
//------------------------------------------------------------------------------CONTIENE LA CLAVE?

    @Override
    public boolean contiene(K claveBuscar) throws NullPointerException {
        return (this.buscar(claveBuscar) == null) ? false : true;
    }
//------------------------------------------------------------------------------CANTIDAD DE NODOS

    @Override
    public int size() {
        return size(this.raiz);
    }

    private int size(NodoBinario<K, V> nodoActual) {
        if (NodoBinario.esNodoVacio(nodoActual)) {
            return 0;
        }
        int sizeIzq = size(nodoActual.getHijoIzquierdo());
        int sizeDer = size(nodoActual.getHijoDerecho());
        return sizeIzq + sizeDer + 1;
    }
//------------------------------------------------------------------------------ALTURA

    @Override
    public int altura() {
        return altura(this.raiz);
    }

    protected int altura(NodoBinario<K, V> nodoActual) {
        if (NodoBinario.esNodoVacio(nodoActual)) {
            return 0;
        }
        int alturaIzq = altura(nodoActual.getHijoIzquierdo());
        int alturaDer = altura(nodoActual.getHijoDerecho());
        if (alturaIzq > alturaDer) {
            return alturaIzq + 1;
        }
        return alturaDer + 1;
    }

    public int alturaIt() {
        int altura = 0;
        if (this.esArbolVacio()) {
            return altura;
        }
        Queue<NodoBinario<K, V>> colaNodos = new LinkedList<>();
        colaNodos.offer(this.raiz);
        while (!colaNodos.isEmpty()) {
            int cantidad = colaNodos.size();
            int posicion = 0;
            while (posicion < cantidad) {
                NodoBinario<K, V> nodoActual = colaNodos.poll();
                if (!nodoActual.esHijoIzquierdoVacio()) {
                    colaNodos.offer(nodoActual.getHijoIzquierdo());
                }
                if (!nodoActual.esHijoDerechoVacio()) {
                    colaNodos.offer(nodoActual.getHijoDerecho());
                }
                posicion++;
            }
            altura++;

        }
        return altura;
    }
//------------------------------------------------------------------------------RECORRIDO POR NIVELES (ITERATIVO)

    @Override
    public List<K> recorridoPorNiveles() {
        List<K> listaClaves = new ArrayList<>();
        if (this.esArbolVacio()) {
            return listaClaves;
        }
        Queue<NodoBinario<K, V>> colaNodos = new LinkedList<>();
        colaNodos.offer(this.raiz);
        while (!colaNodos.isEmpty()) {
            NodoBinario<K, V> nodoActual = colaNodos.poll();
            listaClaves.add(nodoActual.getClave());
            if (!nodoActual.esHijoIzquierdoVacio()) {
                colaNodos.offer(nodoActual.getHijoIzquierdo());
            }
            if (!nodoActual.esHijoDerechoVacio()) {
                colaNodos.offer(nodoActual.getHijoDerecho());
            }
        }
        return listaClaves;
    }
//------------------------------------------------------------------------------RECORRIDO PREORDEN

    @Override
    public List<K> recorridoPreOrden() {
        List<K> preOrden = new ArrayList<>();
        recorridoPreOrden(this.raiz, preOrden);
        return preOrden;

    }

    private void recorridoPreOrden(NodoBinario<K, V> nodoActual, List<K> listaPreOrden) {
        if (NodoBinario.esNodoVacio(nodoActual)) {
            return;
        }
        listaPreOrden.add(nodoActual.getClave());
        recorridoPreOrden(nodoActual.getHijoIzquierdo(), listaPreOrden);
        recorridoPreOrden(nodoActual.getHijoDerecho(), listaPreOrden);
    }

    public List<K> recorridoPreOrdenIt() {
        List<K> recorrido = new ArrayList<>();
        if (this.esArbolVacio()) {
            return recorrido;
        }
        Stack<NodoBinario<K, V>> pilaNodos = new Stack<>();
        pilaNodos.push(this.raiz);

        while (!pilaNodos.isEmpty()) {
            NodoBinario<K, V> nodoActual = pilaNodos.pop();
            recorrido.add(nodoActual.getClave());
            if (!nodoActual.esHijoDerechoVacio()) {
                pilaNodos.push(nodoActual.getHijoDerecho());
            }
            if (!nodoActual.esHijoIzquierdoVacio()) {
                pilaNodos.push(nodoActual.getHijoIzquierdo());
            }
        }
        return recorrido;
    }
//------------------------------------------------------------------------------RECORRIDO INORDEN

    @Override
    public List<K> recorridoInOrden() {
        List<K> inOrden = new ArrayList<>();
        recorridoInOrden(this.raiz, inOrden);
        return inOrden;
    }

    private void recorridoInOrden(NodoBinario<K, V> nodoActual, List<K> recorrido) {
        if (NodoBinario.esNodoVacio(nodoActual)) {
            return;
        }
        recorridoInOrden(nodoActual.getHijoIzquierdo(), recorrido);
        recorrido.add(nodoActual.getClave());
        recorridoInOrden(nodoActual.getHijoDerecho(), recorrido);
    }
//------------------------------------------------------------------------------RECORRIDO POSTORDEN  

    @Override
    public List<K> recorridoPostOrden() {
        List<K> postOrden = new ArrayList<>();
        recorridoPostOrden(this.raiz, postOrden);
        return postOrden;
    }

    private void recorridoPostOrden(NodoBinario<K, V> nodoActual, List<K> recorrido) {
        if (NodoBinario.esNodoVacio(nodoActual)) {
            return;
        }
        recorridoPostOrden(nodoActual.getHijoIzquierdo(), recorrido);
        recorridoPostOrden(nodoActual.getHijoDerecho(), recorrido);
        recorrido.add(nodoActual.getClave());
    }

    public List<K> recorridoPostOrdenIt() {
        List<K> recorrido = new ArrayList<>();
        if (this.esArbolVacio()) {
            return recorrido;
        }
        NodoBinario<K, V> nodoActual = this.raiz;
        Stack<NodoBinario<K, V>> pilaNodos = new Stack<>();
//proceso inicial antes de iterar en la pila, se va por izquierda prioridad
        meterAlaPilaPostOrden(pilaNodos, nodoActual);
//comenzamos a iterar sobre la pila
        while (!pilaNodos.isEmpty()) {
            nodoActual = pilaNodos.pop();
            recorrido.add(nodoActual.getClave());
            if (!pilaNodos.isEmpty()) {
                NodoBinario<K, V> nodoDelTopePila = pilaNodos.peek();//saca el tope (primero de la pila) pero no lo elimina
                if (!nodoDelTopePila.esHijoDerechoVacio() && nodoDelTopePila.getHijoDerecho() != nodoActual) {
                    meterAlaPilaPostOrden(pilaNodos, nodoDelTopePila.getHijoDerecho());
                }
            }
        }

        return recorrido;
    }

    public void meterAlaPilaPostOrden(Stack<NodoBinario<K, V>> pilaNodos, NodoBinario<K, V> nodoActual) {
        while (!NodoBinario.esNodoVacio(nodoActual)) {
            pilaNodos.push(nodoActual);
            if (!nodoActual.esHijoIzquierdoVacio()) {
                nodoActual = nodoActual.getHijoIzquierdo();
            } else {
                nodoActual = nodoActual.getHijoDerecho();
            }
        }
    }
//------------------------------------------------------------------------------OTROS METODOS
//------------------------------------------------------------------------------CANTIDAD DE NODOS CON HIJO DIFERENTE DE VACIO(RECURSIVO) 

    public int cantidadNodoDerechoDiferenteVacio() {
        return cantidadNodoDerechoDiferenteVacio(this.raiz);
    }

    private int cantidadNodoDerechoDiferenteVacio(NodoBinario<K, V> nodoActual) {
        if (NodoBinario.esNodoVacio(nodoActual)) {
            return 0;
        }
        int CantIzq = cantidadNodoDerechoDiferenteVacio(nodoActual.getHijoIzquierdo());
        int CantDer = cantidadNodoDerechoDiferenteVacio(nodoActual.getHijoDerecho());
        if (!NodoBinario.esNodoVacio(nodoActual.getHijoDerecho())) {
            return CantIzq + CantDer + 1;
        }
        return CantIzq + CantDer;
    }
//------------------------------------------------------------------------------CANTIDAD DE NODOS CON HIJO DIFERENTE DE VACIO(ITERATIVO) 

    public int cantidadNodoDerechoDiferenteVacioV2() {
        if (this.esArbolVacio()) {
            return 0;
        }
        int contadorDeNodos = 0;
        Queue<NodoBinario<K, V>> colaNodos = new LinkedList<>();
        colaNodos.offer(this.raiz);
        while (!colaNodos.isEmpty()) {
            NodoBinario<K, V> nodoActual = colaNodos.poll();

            if (!nodoActual.esHijoIzquierdoVacio()) {
                colaNodos.offer(nodoActual.getHijoIzquierdo());
            }

            if (!nodoActual.esHijoDerechoVacio()) {
                colaNodos.offer(nodoActual.getHijoDerecho());
                contadorDeNodos++;
            }

        }
        return contadorDeNodos;

    }
//-------------------------------------------------------CANTIDAD DE NODOS CON HIJO DIFERENTE DE VACIO A PARTIR DE UN NIVEL(Recursivo)

    public int cantidadNodoDerechoDiferenteVacioNivel(int nivel) {
        return cantidadNodoDerechoDiferenteVacioNivel(this.raiz, nivel);
    }

    private int cantidadNodoDerechoDiferenteVacioNivel(NodoBinario<K, V> nodoActual, int nivel) {
        if (NodoBinario.esNodoVacio(nodoActual)) {
            return 0;
        }

        if (nivel == 0) {
            int CantIzq = cantidadNodoDerechoDiferenteVacioNivel(nodoActual.getHijoIzquierdo(), 0);
            int CantDer = cantidadNodoDerechoDiferenteVacioNivel(nodoActual.getHijoDerecho(), 0);
            if (!NodoBinario.esNodoVacio(nodoActual.getHijoDerecho())) {
                return CantIzq + CantDer + 1;
            }
            return CantIzq + CantDer;
        }

        int canti = cantidadNodoDerechoDiferenteVacioNivel(nodoActual.getHijoIzquierdo(), nivel - 1);
        int cantd = cantidadNodoDerechoDiferenteVacioNivel(nodoActual.getHijoDerecho(), nivel - 1);
        return canti + cantd;

    }
//-------------------------------------------------------CANTIDAD DE NODOS CON HIJO DIFERENTE DE VACIO A PARTIR DE UN NIVEL(Iterativo)    

    public int cantidadNodoDerechoDiferenteVacioNivelV2(int nivel) {
        int contadorNodos = 0;
        int altura = 0;
        if (this.esArbolVacio()) {
            return contadorNodos;
        }
        Queue<NodoBinario<K, V>> colaNodos = new LinkedList<>();
        colaNodos.offer(this.raiz);
        while (!colaNodos.isEmpty()) {
            int cantidad = colaNodos.size();
            int posicion = 0;
            while (posicion < cantidad) {
                NodoBinario<K, V> nodoActual = colaNodos.poll();
                if (!nodoActual.esHijoIzquierdoVacio()) {
                    colaNodos.offer(nodoActual.getHijoIzquierdo());
                }
                if (!nodoActual.esHijoDerechoVacio()) {
                    colaNodos.offer(nodoActual.getHijoDerecho());
                }
                if ((!nodoActual.esHijoDerechoVacio()) && (nivel <= altura)) {
                    contadorNodos++;
                }

                posicion++;
            }
            altura++;

        }
        return contadorNodos;
    }

//------------------------------------------------------------------------------RECORRIDO POR NIVELES (ITERATIVO) VALORES   
    public List<V> recorridoPorNivelesValores() {
        List<V> listaClaves = new ArrayList<>();
        if (this.esArbolVacio()) {
            return listaClaves;
        }
        Queue<NodoBinario<K, V>> colaNodos = new LinkedList<>();
        colaNodos.offer(this.raiz);
        while (!colaNodos.isEmpty()) {
            NodoBinario<K, V> nodoActual = colaNodos.poll();
            listaClaves.add(nodoActual.getValor());
            if (!nodoActual.esHijoIzquierdoVacio()) {
                colaNodos.offer(nodoActual.getHijoIzquierdo());
            }
            if (!nodoActual.esHijoDerechoVacio()) {
                colaNodos.offer(nodoActual.getHijoDerecho());
            }
        }
        return listaClaves;
    }
//------------------------------------------------------------------------------RECORRIDO PREORDEN VALORES

    public List<V> recorridoPreOrdenValores() {
        List<V> preOrden = new ArrayList<>();
        recorridoPreOrdenValores(this.raiz, preOrden);
        return preOrden;

    }

    private void recorridoPreOrdenValores(NodoBinario<K, V> nodoActual, List<V> listaPreOrden) {
        if (NodoBinario.esNodoVacio(nodoActual)) {
            return;
        }
        listaPreOrden.add(nodoActual.getValor());
        recorridoPreOrdenValores(nodoActual.getHijoIzquierdo(), listaPreOrden);
        recorridoPreOrdenValores(nodoActual.getHijoDerecho(), listaPreOrden);
    }
//------------------------------------------------------------------------------RECORRIDO INORDEN VALORES

    public List<V> recorridoInOrdenValores() {
        List<V> inOrden = new ArrayList<>();
        recorridoInOrdenValores(this.raiz, inOrden);
        return inOrden;
    }

    private void recorridoInOrdenValores(NodoBinario<K, V> nodoActual, List<V> recorrido) {
        if (NodoBinario.esNodoVacio(nodoActual)) {
            return;
        }
        recorridoInOrdenValores(nodoActual.getHijoIzquierdo(), recorrido);
        recorrido.add(nodoActual.getValor());
        recorridoInOrdenValores(nodoActual.getHijoDerecho(), recorrido);
    }

//------------------------------------------------------------------------------RECORRIDO POSTORDEN VALORES 
    public List<V> recorridoPostOrdenValores() {
        List<V> postOrden = new ArrayList<>();
        recorridoPostOrdenValores(this.raiz, postOrden);
        return postOrden;
    }

    private void recorridoPostOrdenValores(NodoBinario<K, V> nodoActual, List<V> recorrido) {
        if (NodoBinario.esNodoVacio(nodoActual)) {
            return;
        }
        recorridoPostOrdenValores(nodoActual.getHijoIzquierdo(), recorrido);
        recorridoPostOrdenValores(nodoActual.getHijoDerecho(), recorrido);
        recorrido.add(nodoActual.getValor());
    }

}
//---------------------------------------------------------------------------
