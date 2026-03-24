
package com.mycompany.sistemaciclismo;


public abstract class Ciclista {
    private String nombre;
    private int numero;
    private double tiempoAcumulado;
    
    public Ciclista(String nombre, int numero, double tiempoAcumulado){
     this.nombre = nombre;
     this.numero = numero;
     this.tiempoAcumulado = tiempoAcumulado;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public int getNumero(){
        return numero;
    }
    
    public void setTiempoAcumulado(double tiempoAcumulado){
        if(tiempoAcumulado<0){
            throw new IllegalArgumentException("Invalido, el tiempo acumulado no puede ser negativo");
        }
        else{
            this.tiempoAcumulado = tiempoAcumulado;
        }
    }
    public double getTiempoAcumulado(){
        return tiempoAcumulado;
    }
    
    public abstract double CalcularRendimiento();
}
