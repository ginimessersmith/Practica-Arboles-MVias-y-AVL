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
public class ArbolMViasBusqueda<K extends Comparable<K>, V> implements IArbolBusqueda<K, V> {

    protected NodoMVias<K, V> raiz;
    protected int orden;
    protected static final int posicionNoValida = -1;
    protected static final int ordenMinimo = 3;

    public ArbolMViasBusqueda() {
        this.orden = ArbolMViasBusqueda.ordenMinimo;
    }

    public ArbolMViasBusqueda(int orden) throws ExcepcionOrdenNoValido {
        if (orden < ArbolMViasBusqueda.ordenMinimo) {
            throw new ExcepcionOrdenNoValido();
        } else {
            this.orden = orden;
        }
    }
//------------------------------------------------------------------------------INSERTAR

    @Override
    public void insertar(K claveInsertar, V valorInsertar) throws NullPointerException {
        if (claveInsertar == null) {
            throw new NullPointerException("claveInsertar es nula");
        }

        if (valorInsertar == null) {
            throw new NullPointerException("valorInsertar es nula");
        }

        if (this.esArbolVacio()) {
            this.raiz = new NodoMVias<>(this.orden, claveInsertar, valorInsertar);
            return;
        }
        NodoMVias<K, V> nodoActual = this.raiz;
        while (!NodoMVias.esNodoVacio(nodoActual)) {
            int posicionDeClaveInsertar = this.obtenerPosicionClave(nodoActual, claveInsertar);

            if (posicionDeClaveInsertar != ArbolMViasBusqueda.posicionNoValida) {
                nodoActual.setValor(posicionDeClaveInsertar, valorInsertar);
                nodoActual = NodoMVias.nodoVacio();
            } else if (nodoActual.esHoja()) {

                if (!nodoActual.estanClavesLlenas()) {
                    this.insertarClaveValorEnNodo(nodoActual, claveInsertar, valorInsertar);
                } else {
                    NodoMVias<K, V> nuevoHijo = new NodoMVias<K, V>(this.orden, claveInsertar, valorInsertar);
                    int posicionDeHijo = this.obtenerPosicionPorDondeBajar(nodoActual, claveInsertar);
                    nodoActual.setHijo(posicionDeHijo, nuevoHijo);
                }
                nodoActual = NodoMVias.nodoVacio();
            } else {
                int posicionPorDondeBajar = this.obtenerPosicionPorDondeBajar(nodoActual, claveInsertar);
                if (nodoActual.esHijoVacio(posicionPorDondeBajar)) {
                    NodoMVias<K, V> nuevoHijo = new NodoMVias<K, V>(this.orden, claveInsertar, valorInsertar);
                    nodoActual.setHijo(posicionPorDondeBajar, nuevoHijo);
                    nodoActual = NodoMVias.nodoVacio();
                } else {
                    nodoActual = nodoActual.getHijo(posicionPorDondeBajar);
                }

            }

        }

    }

    @Override
    public V eliminar(K claveEliminar) throws NullPointerException {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    @Override
    public V buscar(K claveBuscar) throws NullPointerException {
        if (claveBuscar == null) {
            throw new NullPointerException("error la clave es nula");
        }
        NodoMVias<K, V> nodoActual = this.raiz;
        while (!NodoMVias.esNodoVacio(nodoActual)) {

            boolean huboCambioDeNodo = false;
            for (int i = 0; i < nodoActual.cantidadClavesNoVacios() && !huboCambioDeNodo; i++) {
                K claveActual = nodoActual.getClave(i);
                if (claveActual.compareTo(claveBuscar) == 0) {
                    return nodoActual.getValor(i);
                }

                if (claveBuscar.compareTo(claveActual) < 0) {
                    nodoActual = nodoActual.getHijo(i);
                    huboCambioDeNodo = true;
                }
            }
            if (!huboCambioDeNodo) {
                nodoActual = nodoActual.getHijo(orden - 1);
            }
        }
        return null;
    }
//-------------------------------------------------------------------------------OBTENER POSICION A INSERTAR O POSICION INVALIDA

    private int obtenerPosicionClaveV2(NodoMVias<K, V> nodoActual, K claveInsertar) {
        int posicion = 0, acumulador = 0;

        if (nodoActual.cantidadClavesNoVacios() == orden - 1) {
            return -1;
        }
        while (acumulador < nodoActual.cantidadClavesNoVacios()) {
            if (nodoActual.getClave(posicion).compareTo(claveInsertar) >= 0) {
                return posicion;
            } else {
                posicion++;
            }
            acumulador++;
        }
        return posicion;

    }

    protected int obtenerPosicionClave(NodoMVias<K, V> nodoActual, K claveBuscar) {
        for (int i = 0; i < nodoActual.cantidadClavesNoVacios(); i++) {
            K claveActual = nodoActual.getClave(i);
            if (claveBuscar.compareTo(claveActual) == 0) {
                return i;
            }
        }
        return ArbolMViasBusqueda.posicionNoValida;
    }

    protected int obtenerPosicionPorDondeBajar(NodoMVias<K, V> nodoActual, K claveBuscar) {
        for (int i = 0; i < nodoActual.cantidadClavesNoVacios(); i++) {
            K claveActual = nodoActual.getClave(i);
            if (claveBuscar.compareTo(claveActual) < 0) {
                return i;
            }
        }
        return nodoActual.cantidadClavesNoVacios();
    }

    protected void insertarClaveValorEnNodo(NodoMVias<K, V> nodoActual, K claveInsertar, V valorInsertar) {
        for (int i = 0; i < nodoActual.cantidadClavesNoVacios(); i++) {
            K claveActual = nodoActual.getClave(i);
            V valorActual = nodoActual.getValor(i);
            if (claveInsertar.compareTo(claveActual) == 0) {
                nodoActual.setValor(i, valorInsertar);
            }

            if (claveInsertar.compareTo(claveActual) < 0) {
                nodoActual.setClave(i, claveInsertar);
                nodoActual.setValor(i, valorInsertar);
                claveInsertar = claveActual;
                valorInsertar = valorActual;
            }
        }
        nodoActual.setClave(nodoActual.cantidadClavesNoVacios(), claveInsertar);
        nodoActual.setValor(nodoActual.cantidadClavesNoVacios(), valorInsertar);
    }
//------------------------------------------------------------------------------CONTIENE

    @Override
    public boolean contiene(K claveBuscar) throws NullPointerException {
        return this.buscar(claveBuscar) != null;
    }

    public int size() {
        int cantidad=0;
        Queue<NodoMVias<K,V>> colaNodos=new LinkedList<>();
        colaNodos.offer(this.raiz);
        while(!colaNodos.isEmpty()){
            NodoMVias<K,V> nodoActual=colaNodos.poll();
            cantidad++;
            for(int i=0;i<this.orden;i++){
                if(!NodoMVias.esNodoVacio(nodoActual)){
                    colaNodos.offer(nodoActual);
                }
            }
        }
        return cantidad;
    }

    public int altura(NodoMVias<K, V> nodoActual) {
        if (NodoMVias.esNodoVacio(nodoActual)) {
            return 0;
        }
        int alturaMayorDeHijos = 0;
        for (int i = 0; i < orden; i++) {
            int alturaDelHijoActual = altura(nodoActual.getHijo(i));
            if (alturaDelHijoActual > alturaMayorDeHijos) {
                alturaMayorDeHijos=alturaDelHijoActual ;
            }
        }
        return alturaMayorDeHijos+1;
    }

    @Override
    public void vaciarArbol() {
        this.raiz = NodoMVias.nodoVacio();
    }

    @Override
    public boolean esArbolVacio() {
        return NodoMVias.esNodoVacio(raiz);
    }

    @Override
    public List<K> recorridoPorNiveles() {
        List<K> listaClaves = new ArrayList<>();
        if (!this.esArbolVacio()) {
            Queue<NodoMVias<K, V>> colaNodos = new LinkedList<>();
            colaNodos.offer(this.raiz);
            while (!colaNodos.isEmpty()) {
                NodoMVias<K, V> nodoActual = colaNodos.poll();

                for (int i = 0; i < nodoActual.cantidadClavesNoVacios(); i++) {
                    listaClaves.add(nodoActual.getClave(i));

                    if (!nodoActual.esHijoVacio(i)) {
                        colaNodos.offer(nodoActual.getHijo(i));
                    }

                }
                if (!nodoActual.esHijoVacio(orden - 1)) {
                    colaNodos.offer(nodoActual.getHijo(orden - 1));
                }
            }
        }
        return listaClaves;
    }

    @Override
    public List<K> recorridoPreOrden() {
        List<K> listaClaves = new ArrayList<>();
        recorridoPreOrden(this.raiz, listaClaves);
        return listaClaves;
    }

    private void recorridoPreOrden(NodoMVias<K, V> nodoActual, List<K> listaClaves) {
        if (NodoMVias.esNodoVacio(nodoActual)) {
            return;
        }
        for (int i = 0; i < nodoActual.cantidadClavesNoVacios(); i++) {
            listaClaves.add(nodoActual.getClave(i));//visito el nodo actual
            recorridoPreOrden(nodoActual.getHijo(i), listaClaves);//recorrido preorden izquierda
        }
        recorridoPreOrden(nodoActual.getHijo(orden - 1), listaClaves);
    }

    @Override
    public List<K> recorridoInOrden() {
        List<K> listaInOrden = new ArrayList<>();
        recorridoInOrden(this.raiz, listaInOrden);
        return listaInOrden;
    }

    private void recorridoInOrden(NodoMVias<K, V> nodoActual, List<K> listaInOrden) {
        if (NodoMVias.esNodoVacio(nodoActual)) {
            return;
        }

        for (int i = 0; i < nodoActual.cantidadClavesNoVacios(); i++) {
            recorridoInOrden(nodoActual.getHijo(i), listaInOrden);//imaginando la izquierda
            listaInOrden.add(nodoActual.getClave(i));
        }
        recorridoInOrden(nodoActual.getHijo(orden - 1), listaInOrden);//imaginando la derecha
    }

    @Override
    public List<K> recorridoPostOrden() {
        List<K> listaClaves = new ArrayList<>();
        recorridoPostOrden(this.raiz, listaClaves);
        return listaClaves;
    }

    private void recorridoPostOrden(NodoMVias<K, V> nodoActual, List<K> listaClaves) {
        if (NodoMVias.esNodoVacio(nodoActual)) {
            return;
        }
        recorridoPostOrden(nodoActual.getHijo(0), listaClaves);//imaginando la derecha
        for (int i = 0; i < nodoActual.cantidadClavesNoVacios(); i++) {
            recorridoPostOrden(nodoActual.getHijo(i + 1), listaClaves);//imaginando la izquierda
            listaClaves.add(nodoActual.getClave(i));
        }

    }

    @Override
    public int cantidadNodoDerechoDiferenteVacio() {
        return cantidadNodoDerechoDiferenteVacio(this.raiz);
    }

    private int cantidadNodoDerechoDiferenteVacio(NodoMVias<K, V> nodoActual) {
        return 0;
    }

    @Override
    public int altura() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

}
/*
private void InsertaClaveValorEnNodo(NodoMVias<K, V> nodoActual, K claveInsertar,V valor) {
cantidadClavesNoVacios();acumulador=0, i=0;auxActual=claveInsertar;
   while(acumulador<cantidadClavesNoVacios()){
      if(auxActual==nodoActual(i)){        
        nodoActual.setClave(i)=claveInsertar;
        return;        
        }
        
        if(auxActual<nodoActual(i)){
        auxNodo=nodoActual(i);
        nodo.setClave(i)=auxActual;
        auxActual=auxNodo;;
        i++;
        acumulador++;
        }else{
        i++;
        acumulador++;
       }   

   } 
   nodoActual.setClave(i)=auxActual;
   return;
}
otro metodo:
 */
