package main.java.com.example;

 

public class BuqueCarga extends Transporte {

    private int cantidadContenedores;

    // Constructor
    public BuqueCarga(String idTransporte, double combustible, double capacidadCarga, int cantidadContenedores) {
        super(idTransporte, combustible, capacidadCarga);
        this.cantidadContenedores = cantidadContenedores;
    }

    public void atracarEnPuerto() {
        System.out.println("El buque " + getIdTransporte() + " está listo para descarga.");
    }

    public void mostrarDatos() {
        double costoViaje = getCapacidadCarga() * 50;

        System.out.println("----- DATOS DEL BUQUE -----");
        System.out.println("ID: " + getIdTransporte());
        System.out.println("Combustible: " + getCombustible());
        System.out.println("Capacidad: " + getCapacidadCarga());
        System.out.println("Contenedores: " + cantidadContenedores);
        System.out.println("Costo estimado viaje (USD): " + costoViaje);
    }
}