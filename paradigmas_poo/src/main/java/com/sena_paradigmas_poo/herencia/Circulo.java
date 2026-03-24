package main.java.com.sena_paradigmas_poo.herencia;

public class Circulo extends Figura {

    private double radio;

    public Circulo(String nombre, double radio){
        super(nombre); // hereda constructor
        this.radio = radio;
    }

    public double calcularArea(){
        return Math.PI * Math.pow(radio, 2);
    }

    public void mostrarDatos(){
        mostrarInformacion(); // método heredado
        System.out.println("Radio: " + radio);
        System.out.println("Área: " + calcularArea());
    }
}