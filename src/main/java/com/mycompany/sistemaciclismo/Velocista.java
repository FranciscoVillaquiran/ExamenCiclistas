
package com.mycompany.sistemaciclismo;


public class Velocista extends Ciclista {
    private int velocidadMaxima;
    
    public Velocista (String nombre, int numero, int tiempoAcumulado){
        super(nombre, numero, tiempoAcumulado);
    }
    
    public void acelerar(){
        System.out.println("El velocista hace un sprint de Hermes!!!");
    }
    
    @Override
    public double CalcularRendimiento(){
        velocidadMaxima = (velocidadMaxima/50)*100;
        return velocidadMaxima;
    }
}
