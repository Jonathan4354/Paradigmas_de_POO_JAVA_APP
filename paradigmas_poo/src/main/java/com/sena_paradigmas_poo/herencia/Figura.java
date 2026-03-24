package main.java.com.sena_paradigmas_poo.herencia;

public class Figura {

    protected String nombre;

    // Constructor
    public Figura(String nombre){
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void mostrarInformacion(){
        System.out.println("Nombre de la figura: " + nombre);
    }
}