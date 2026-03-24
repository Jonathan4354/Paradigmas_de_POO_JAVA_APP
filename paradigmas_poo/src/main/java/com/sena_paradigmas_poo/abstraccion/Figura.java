package main.java.com.sena_paradigmas_poo.abstraccion;

public abstract class Figura {

    protected String nombre;

    public Figura(String nombre){
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract double calcularArea();

    public void mostrarInformacion(){
        System.out.println("Nombre de la Figura: " + nombre);
    }
}