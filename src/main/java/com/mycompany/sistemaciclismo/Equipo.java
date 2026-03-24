
package com.mycompany.sistemaciclismo;
import java.util.List;
import java.util.ArrayList;

public class Equipo {
    private String nombre;
    private List<Ciclista> ciclistas;
    
    public Equipo(String nombre){
        this.nombre = nombre;
        this.ciclistas = new ArrayList<>();
    }
    
    public void agregarCiclista(Ciclista c){
        if (ciclistas.size() < 3){
            ciclistas.add(c);
        }
    }
    
    public void mostrarInfo(){
        System.out.println("Equipo: "+nombre);
        for (Ciclista c : ciclistas) {
            System.out.println(c.getNombre()+" ("+c.getClass().getSimpleName()+") - "+c.getNumero());
        }
    }
    
    public double calcularTiempoTotalEquipo(){
        double Total = 0;
        for (Ciclista c : ciclistas) {
            Total += c.getTiempoAcumulado();
        }
        return Total;
    }
    
    public String getNombre(){
        return nombre;
    }
  
    Iterable<Ciclista> getEquipo() {
        return ciclistas;
    }
}
