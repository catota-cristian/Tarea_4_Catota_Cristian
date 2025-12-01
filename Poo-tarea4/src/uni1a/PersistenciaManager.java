package uni1a;

import java.io.*;
import java.util.*;

public class PersistenciaManager {
    
    public void guardarContenidosCSV(List<ContenidoAudiovisual> contenidos, String archivoSalida) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(archivoSalida))) {
            writer.println("id,titulo,duracion,genero,tipo,atributo_especial");
            
            for (IContenidoPersistible contenido : contenidos) {
                writer.println(contenido.toCSV());
            }
            System.out.println("✓ Datos guardados en: " + archivoSalida);
        } catch (IOException e) {
            System.out.println("✗ Error guardando archivo: " + archivoSalida);
        }
    }
    
    public List<String[]> leerArchivoCSV(String nombreArchivo) {
        List<String[]> datos = new ArrayList<>();
        try (BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            boolean esPrimeraLinea = true;
            
            while ((linea = lector.readLine()) != null) {
                if (esPrimeraLinea) {
                    esPrimeraLinea = false;
                    continue;
                }
                String[] campos = linea.split(",");
                datos.add(campos);
            }
            System.out.println("✓ " + nombreArchivo + " leído - " + datos.size() + " registros");
        } catch (IOException e) {
            System.out.println("✗ Error leyendo " + nombreArchivo + ": " + e.getMessage());
        }
        return datos;
    }
}