package main.java.com.sena_paradigmas_poo.encapsulacion;

public class Circulo extends Figura {

    private double radio;

    public Circulo(String nombre, double radio){
        super(nombre);
        this.radio = radio;
    }

    // Getter
    public double getRadio() {
        return radio;
    }

    // Setter con validación
    public void setRadio(double radio) {
        if(radio > 0){
            this.radio = radio;
        }
    }

    public double calcularArea(){
        return Math.PI * Math.pow(radio, 2);
    }
}