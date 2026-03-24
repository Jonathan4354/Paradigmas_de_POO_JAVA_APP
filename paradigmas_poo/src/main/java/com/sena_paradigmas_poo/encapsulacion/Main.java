package main.java.com.sena_paradigmas_poo.encapsulacion;

public class Main {
    public static void main(String[] args) {

        Rectangulo r = new Rectangulo("Rectángulo", 4, 5);
        Circulo c = new Circulo("Círculo", 3);

        // Usando setters (encapsulación)
        r.setBase(10);
        r.setAltura(6);
        c.setRadio(7);

        // Mostrando resultados
        System.out.println("Rectángulo:");
        System.out.println("Nombre: " + r.getNombre());
        System.out.println("Base: " + r.getBase());
        System.out.println("Altura: " + r.getAltura());
        System.out.println("Área: " + r.calcularArea());

        System.out.println("------------------");

        System.out.println("Círculo:");
        System.out.println("Nombre: " + c.getNombre());
        System.out.println("Radio: " + c.getRadio());
        System.out.println("Área: " + c.calcularArea());
    }
}