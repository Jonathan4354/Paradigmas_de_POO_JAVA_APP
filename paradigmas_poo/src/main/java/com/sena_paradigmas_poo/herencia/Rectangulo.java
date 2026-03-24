package main.java.com.sena_paradigmas_poo.herencia;

public class Rectangulo extends Figura {

    private double base;
    private double altura;

    public Rectangulo(String nombre, double base, double altura){
        super(nombre);
        this.base = base;
        this.altura = altura;
    }

    public double calcularArea(){
        return base * altura;
    }

    public void mostrarDatos(){
        mostrarInformacion(); // heredado
        System.out.println("Base: " + base);
        System.out.println("Altura: " + altura);
        System.out.println("Área: " + calcularArea());
    }
}