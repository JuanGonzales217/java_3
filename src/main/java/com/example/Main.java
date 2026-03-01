package main.java.com.example;


import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Instanciación segura
        CamionDeReparto camion = new CamionDeReparto("CAM01", 80.0, 5000.0, true);
        BuqueCarga buque = new BuqueCarga("BUQ01", 90.0, 20000.0, 50);

        // Validación
        camion.setCombustible(-20);
        System.out.println("Combustible del camión después de prueba: " + camion.getCombustible());

        // Polimorfismo
        ArrayList<Transporte> flota = new ArrayList<>();
        flota.add(camion);
        flota.add(buque);

        for (Transporte t : flota) {
            t.viajar(100);
        }

        System.out.println("\nDespués de viajar 100km:");
        System.out.println("Camión combustible: " + camion.getCombustible());
        System.out.println("Buque combustible: " + buque.getCombustible());

        buque.atracarEnPuerto();
        buque.mostrarDatos();
    }
}