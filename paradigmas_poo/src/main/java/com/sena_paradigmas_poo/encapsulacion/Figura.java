package main.java.com.sena_paradigmas_poo.encapsulacion;

public class Figura {

    private String nombre;

    // Constructor
    public Figura(String nombre){
        this.nombre = nombre;
    }

    // Getter
    public String getNombre(){
        return nombre;
    }

    // Setter
    public void setNombre(String nombre){
        if(nombre != null && !nombre.isEmpty()){
            this.nombre = nombre;
        }
    }
}