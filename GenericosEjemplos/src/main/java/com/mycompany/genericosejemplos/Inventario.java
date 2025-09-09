/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.genericosejemplos;

import java.util.ArrayList;

/**
 *
 * @author Flores
 */
public class Inventario<T extends MaterialDigital>{
    public List<T> materiales = new ArrayList<T>();
    
    public void Agregar(T material){
        materiales.add(material);
    }

    public void mostrarInventario(){
        for(T m:materiales){
            m.ShowInfo();
        }
    }
           
}
