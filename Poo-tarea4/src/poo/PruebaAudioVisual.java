package poo;
import uni1a.*;

public class PruebaAudioVisual {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE CONTENIDO AUDIOVISUAL CON MVC ===");
        System.out.println("Inicializando controlador...");
        
        // Crear el controlador que manejará todo el sistema MVC
        AudiovisualController controlador = new AudiovisualController();
        
        // Ejecutar la aplicación
        controlador.ejecutar();
        
        System.out.println("=== APLICACIÓN FINALIZADA ===");
    }
}