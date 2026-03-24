package main.java.com.sena_paradigmas_poo.asociacion;

public class Circulo extends Figura {

    private double radio;

    public Circulo(String nombre, double radio){
        super(nombre);
        this.radio = radio;
    }

    public double calcularArea(){
        return Math.PI * Math.pow(radio, 2);
    }
}