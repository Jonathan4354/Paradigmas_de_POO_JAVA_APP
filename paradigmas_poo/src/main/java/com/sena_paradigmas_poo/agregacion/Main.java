package main.java.com.sena_paradigmas_poo.agregacion;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Las figuras existen por separado
        Circulo c = new Circulo("Círculo", 5);
        Rectangulo r = new Rectangulo("Rectángulo", 4, 6);

        ArrayList<Figura> lista = new ArrayList<>();
        lista.add(c);
        lista.add(r);

        // Se agregan a la galería
        Galeria galeria = new Galeria(lista);

        galeria.mostrarGaleria();
    }
}