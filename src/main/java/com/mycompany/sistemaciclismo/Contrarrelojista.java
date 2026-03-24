
package com.mycompany.sistemaciclismo;

public class Contrarrelojista extends Ciclista {
    private double aerodinamica;
    
    public Contrarrelojista(String nombre, int numero, int tiempoAcumulado){
        super(nombre, numero, tiempoAcumulado);
    }
    
    public void MantenerRitmo(){
        System.out.println("El Contrarrelojista sostiene increiblemente el ritmo!!");
    }
    
    @Override
    public double CalcularRendimiento(){
        aerodinamica *= 100;
        return aerodinamica;
    }
}
