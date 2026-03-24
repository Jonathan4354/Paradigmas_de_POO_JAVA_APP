package main.java.com.sena_paradigmas_poo.herencia;

public class Main {
    public static void main(String[] args) {

        Circulo c = new Circulo("Círculo", 5);
        Rectangulo r = new Rectangulo("Rectángulo", 4, 6);

        System.out.println("CÍRCULO:");
        c.mostrarDatos();

        System.out.println("------------------");

        System.out.println("RECTÁNGULO:");
        r.mostrarDatos();
    }
}