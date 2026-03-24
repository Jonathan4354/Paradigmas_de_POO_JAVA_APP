package main.java.com.sena_paradigmas_poo.composicion;

public abstract class Figura {

    protected String nombre;

    public Figura(String nombre){
        this.nombre = nombre;
    }

    public abstract double calcularArea();

    public void mostrarInformacion(){
        System.out.println("Figura: " + nombre);
    }
}