package main.java.com.sena_paradigmas_poo.abstraccion;

public class Main {
    public static void main(String[] args) {

        Circulo circulo = new Circulo("Circulo", 5);
        Rectangulo rectangulo = new Rectangulo("Rectangulo", 4, 5);

        circulo.mostrarInformacion();
        rectangulo.mostrarInformacion();
    }
}