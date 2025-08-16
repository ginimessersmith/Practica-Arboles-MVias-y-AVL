/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arboles;

/**
 *
 * @author Gino
 */
class ExcepcionOrdenNoValido extends Exception {
    public ExcepcionOrdenNoValido(){
        this("Orden minimo es 3");
    }
    
    public ExcepcionOrdenNoValido (String msg){
    super(msg);
    }
}
