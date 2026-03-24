package main.java.com.sena_paradigmas_poo.asociacion;

public class Dibujante {

    private String nombre;

    public Dibujante(String nombre){
        this.nombre = nombre;
    }

    // Asociación: usa Figura pero no la posee
    public void dibujar(Figura figura){
        System.out.println(nombre + " está dibujando:");
        figura.mostrar();
    }
}