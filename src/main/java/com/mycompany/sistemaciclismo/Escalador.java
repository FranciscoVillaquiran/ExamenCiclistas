
package com.mycompany.sistemaciclismo;

public class Escalador extends Ciclista{
    private int resistenciaMontana;
    
    public Escalador(String nombre, int numero, int tiempoAcumulado){
        super(nombre, numero, tiempoAcumulado);
    }
    
    public void escalar(){
        System.out.println("El escalador hace una escalada fascinante!!");
    }
    
    @Override
    public double CalcularRendimiento(){
        resistenciaMontana = (resistenciaMontana/10)*100;
        return resistenciaMontana;
    }
}
