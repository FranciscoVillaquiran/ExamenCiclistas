
package com.mycompany.sistemaciclismo;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Carrera {
    private String nombre;
    private List<Equipo> equipos;
    private int distancia;
    private Random random = new Random();
    
    public Carrera(String nombre, int distancia){
        this.nombre = nombre;
        this.distancia = distancia;
        this.equipos = new ArrayList<>();
    }
    
    public void inscribirEquipo(Equipo e){
        if (equipos.size() < 2){
            equipos.add(e);
        }
    }
    
    public void simularCarrera(){
        for (Equipo c : equipos) {
            for (Ciclista p : c.getEquipo()) {
                double TiempoBase = distancia/(30+p.CalcularRendimiento());
                double TiempoFinal = TiempoBase+(random.nextInt(10));
                p.setTiempoAcumulado(TiempoFinal);
            }
        }
    }
    
    public void mostrarClasificacion(){
        for (Equipo c : equipos) {
            for (Ciclista p : c.getEquipo()) {
                double mayor = p.getTiempoAcumulado();
                double[] clasificacion = new double[6];
                for (double i = 0; i < 6; i++) {
                    if (mayor < p.getTiempoAcumulado()){
                        clasificacion[i] = mayor;
                    }
                    System.out.println(clasificacion[i]);
                }
            }
        }
    }
}
