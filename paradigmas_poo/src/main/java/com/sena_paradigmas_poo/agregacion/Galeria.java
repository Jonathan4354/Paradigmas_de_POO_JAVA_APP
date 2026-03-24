package main.java.com.sena_paradigmas_poo.agregacion;

import java.util.List;

public class Galeria {

    private List<Figura> figuras;

    // Recibe las figuras (NO las crea)
    public Galeria(List<Figura> figuras){
        this.figuras = figuras;
    }

    public void mostrarGaleria(){
        System.out.println("Galería de figuras:");
        for(Figura f : figuras){
            f.mostrarInformacion();
            System.out.println("------------------");
        }
    }
}