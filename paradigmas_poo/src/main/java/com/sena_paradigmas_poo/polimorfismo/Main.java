package main.java.com.sena_paradigmas_poo.polimorfismo;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Lista de tipo Figura (clave del polimorfismo)
        ArrayList<Figura> figuras = new ArrayList<>();

        figuras.add(new Circulo("Círculo", 5));
        figuras.add(new Rectangulo("Rectángulo", 4, 6));

        for(Figura f : figuras){
            f.mostrarInformacion(); // comportamiento diferente según el objeto
            System.out.println("------------------");
        }
    }
}