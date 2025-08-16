
import Arboles.ArbolBinarioBusqueda;
import Arboles.ArbolMViasBusqueda;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Gino
 */
public class prueba1 {

    public static void main(String[] args) {

        int x;
        Scanner leer = new Scanner(System.in);
        ArbolBinarioBusqueda<Integer, String> arbol1 = new ArbolBinarioBusqueda<>();

        arbol1.insertar(70, "HM");
        arbol1.insertar(35, "EK");
        arbol1.insertar(80, "TA");
        arbol1.insertar(36, "FE");
        arbol1.insertar(81, "VB");
        arbol1.insertar(79, "MK");
        arbol1.insertar(75, "LP");
        arbol1.insertar(15, "CP");
        arbol1.insertar(16, "CZ");
        arbol1.insertar(10, "CA");
        arbol1.insertar(11, "CF");

        arbol1.insertar(77, "LP");
        arbol1.insertar(90, "LP");

        System.out.println("Recorrido PreOrden del Arbol 1 (Claves) : " + arbol1.recorridoPreOrden());
        System.out.println("Recorrido InOrden del Arbol 1 (Claves) : " + arbol1.recorridoInOrden());
        System.out.println("Recorrido PostOrden del Arbol 1 (Claves) : " + arbol1.recorridoPostOrden());
        System.out.println("Recorrido PreOrden del Arbol 1 (Valores) : " + arbol1.recorridoPreOrdenValores());
        System.out.println("Recorrido InOrden del Arbol 1 (Valores) : " + arbol1.recorridoInOrdenValores());
        System.out.println("Recorrido PostOrden del Arbol 1 (Valores) : " + arbol1.recorridoPostOrdenValores());
        System.out.println("La cantidad de nodos es : " + arbol1.size());
        System.out.println("La Altura del Arbol es : " + arbol1.altura());
        System.out.println("La Altura del Arbol es (ITERATIVO) : " + arbol1.alturaIt());
        System.out.println("La cantidad de nodos con Hijos derechos distintos de vacio (RECURSIVO) es : " + arbol1.cantidadNodoDerechoDiferenteVacio());
        System.out.println("La cantidad de nodos con Hijos derechos distintos de vacio (ITERATIVO) es : " + arbol1.cantidadNodoDerechoDiferenteVacioV2());
        System.out.println("Ingrese un valor numerico");
        x = leer.nextInt();

        System.out.println("La cantidad de nodos con Hijos derechos distintos de vacio a partir del nivel " + x + " (RECURSIVO) es : " + arbol1.cantidadNodoDerechoDiferenteVacioNivel(x));
        System.out.println("La cantidad de nodos con Hijos derechos distintos de vacio a partir del nivel " + x + " (ITERATIVO) es : " + arbol1.cantidadNodoDerechoDiferenteVacioNivelV2(x));
        System.out.println("--------------------------------------------------------------------------");
        System.out.println("Recorrido PreOrden del Arbol 1 (Claves ITERATIVO) : " + arbol1.recorridoPreOrdenIt());
        System.out.println("Recorrido PostOrden del Arbol 1 (Claves ITERATIVO) : " + arbol1.recorridoPostOrdenIt());
        //----------------------------------------------------MVIAS
        System.out.println("------------------------------------------------------------          MVIAS: ");
        ArbolMViasBusqueda<Integer,String> arbolMVias = new ArbolMViasBusqueda<>();
        
    }
}
