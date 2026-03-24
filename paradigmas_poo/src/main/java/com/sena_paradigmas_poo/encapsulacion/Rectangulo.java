package main.java.com.sena_paradigmas_poo.encapsulacion;

public class Rectangulo extends Figura {

    private double base;
    private double altura;

    public Rectangulo(String nombre, double base, double altura){
        super(nombre);
        this.base = base;
        this.altura = altura;
    }

    // Getter y Setter base
    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        if(base > 0){
            this.base = base;
        }
    }

    // Getter y Setter altura
    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        if(altura > 0){
            this.altura = altura;
        }
    }

    public double calcularArea(){
        return base * altura;
    }
}