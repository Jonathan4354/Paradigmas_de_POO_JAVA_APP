package main.java.com.sena_paradigmas_poo.asociacion;

public class Main {
    public static void main(String[] args) {

        Circulo c = new Circulo("Círculo", 5);
        Rectangulo r = new Rectangulo("Rectángulo", 4, 6);

        Dibujante d = new Dibujante("Juan");

        d.dibujar(c);
        System.out.println("------------------");
        d.dibujar(r);
    }
}