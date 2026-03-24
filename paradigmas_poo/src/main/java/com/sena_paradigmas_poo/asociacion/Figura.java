package main.java.com.sena_paradigmas_poo.asociacion;

public class Figura {

    private String nombre;

    public Figura(String nombre){
        this.nombre = nombre;
    }

    public String getNombre(){
        return nombre;
    }

    public void mostrar(){
        System.out.println("Figura: " + nombre);
    }
}