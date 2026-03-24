package main.java.com.sena_paradigmas_poo.composicion;

import java.util.ArrayList;
import java.util.List;

public class Casa {

    private List<Figura> partes;

    public Casa(){
        partes = new ArrayList<>();

        // 🔥 AQUÍ está la composición:
        // La casa CREA sus propias figuras
        partes.add(new Rectangulo("Pared", 10, 5));
        partes.add(new Circulo("Ventana", 2));
    }

    public void mostrarCasa(){
        System.out.println("Partes de la casa:");
        for(Figura f : partes){
            f.mostrarInformacion();
            System.out.println("------------------");
        }
    }
}