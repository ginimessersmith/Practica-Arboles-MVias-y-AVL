/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package Arboles;

/**
 *
 * @author Gino
 */
import java.util.*;
public interface IArbolBusqueda<K extends Comparable<K>, V> {

    void insertar(K claveInsertar, V valorInsertar) throws NullPointerException;

    V eliminar(K claveEliminar) throws NullPointerException;

    V buscar(K claveBuscar) throws NullPointerException;
    boolean contiene(K claveBuscar) throws NullPointerException;
    int size();
    int altura();
    void vaciarArbol();
    boolean esArbolVacio();
    List<K> recorridoPorNiveles();
    List<K> recorridoPreOrden();
    List<K> recorridoInOrden();
    List<K> recorridoPostOrden();
    int cantidadNodoDerechoDiferenteVacio();
}
