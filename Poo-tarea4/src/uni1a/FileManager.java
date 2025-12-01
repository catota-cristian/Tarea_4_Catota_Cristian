package uni1a;

import java.io.*;
import java.util.*;

public class FileManager {
    private PersistenciaManager persistencia;
    
    public FileManager() {
        this.persistencia = new PersistenciaManager();
    }
    
    // ========== MÉTODOS PRIVADOS AUXILIARES ==========
    
    private void crearArchivoCSV(String nombreArchivo, String[] lineas) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nombreArchivo))) {
            for (String linea : lineas) {
                writer.println(linea);
            }
            System.out.println("✓ " + nombreArchivo + " creado automáticamente");
        } catch (IOException e) {
            System.out.println("✗ Error creando " + nombreArchivo + ": " + e.getMessage());
        }
    }
    
    // ========== CREACIÓN DE ARCHIVOS ==========
    
    public void crearArchivosCSVSiNoExisten() {
        crearArchivoPeliculasSiNoExiste();
        crearArchivoSeriesSiNoExiste();
        crearArchivoDocumentalesSiNoExiste();
        crearArchivoActoresSiNoExiste();
        crearArchivoInvestigadoresSiNoExiste();
    }
    
    private void crearArchivoPeliculasSiNoExiste() {
        File archivo = new File("peliculas.csv");
        if (!archivo.exists()) {
            String[] lineas = {
                "id,titulo,duracion,genero,estudio",
                "1,Avatar,162,Ciencia Ficción,20th Century Studios",
                "2,El Padrino,175,Drama,Paramount Pictures",
                "3,Toy Story,81,Animación,Pixar"
            };
            crearArchivoCSV("peliculas.csv", lineas);
        }
    }
    
    private void crearArchivoSeriesSiNoExiste() {
        File archivo = new File("series.csv");
        if (!archivo.exists()) {
            String[] lineas = {
                "id,titulo,duracionEpisodio,genero,temporadas",
                "1,Game of Thrones,60,Fantasia,8",
                "2,Stranger Things,50,Ciencia Ficción,4"
            };
            crearArchivoCSV("series.csv", lineas);
        }
    }
    
    private void crearArchivoDocumentalesSiNoExiste() {
        File archivo = new File("documentales.csv");
        if (!archivo.exists()) {
            String[] lineas = {
                "id,titulo,duracion,genero,tema",
                "1,Cosmos,45,Ciencia,Astronomía",
                "2,The Social Dilemma,94,Documental,Tecnología"
            };
            crearArchivoCSV("documentales.csv", lineas);
        }
    }
    
    private void crearArchivoActoresSiNoExiste() {
        File archivo = new File("actores.csv");
        if (!archivo.exists()) {
            String[] lineas = {
                "nombre,edad,peliculas",
                "Sam Worthington,47,Avatar",
                "Zoe Saldaña,45,Avatar"
            };
            crearArchivoCSV("actores.csv", lineas);
        }
    }
    
    private void crearArchivoInvestigadoresSiNoExiste() {
        File archivo = new File("investigadores.csv");
        if (!archivo.exists()) {
            String[] lineas = {
                "nombre,especialidad,documentales",
                "Neil deGrasse Tyson,Astrofísica,Cosmos"
            };
            crearArchivoCSV("investigadores.csv", lineas);
        }
    }
    
    // ========== CARGA DE DATOS ==========
    
    public List<ContenidoAudiovisual> cargarTodosContenidos() {
        crearArchivosCSVSiNoExisten();
        List<ContenidoAudiovisual> contenidos = new ArrayList<>();
        
        contenidos.addAll(cargarPeliculas());
        contenidos.addAll(cargarSeries());
        contenidos.addAll(cargarDocumentales());
        
        System.out.println("✓ Total de contenidos cargados: " + contenidos.size());
        return contenidos;
    }
    
    private List<Pelicula> cargarPeliculas() {
        List<Pelicula> peliculas = new ArrayList<>();
        List<String[]> datosPeliculas = persistencia.leerArchivoCSV("peliculas.csv");
        
        for (String[] datos : datosPeliculas) {
            if (datos.length >= 5) {
                try {
                    peliculas.add(new Pelicula(
                        datos[1].trim(), 
                        Integer.parseInt(datos[2].trim()), 
                        datos[3].trim(), 
                        datos[4].trim()
                    ));
                } catch (NumberFormatException e) {
                    System.out.println("✗ Error en datos de película: " + Arrays.toString(datos));
                }
            }
        }
        return peliculas;
    }
    
    private List<SerieDeTV> cargarSeries() {
        List<SerieDeTV> series = new ArrayList<>();
        List<String[]> datosSeries = persistencia.leerArchivoCSV("series.csv");
        
        for (String[] datos : datosSeries) {
            if (datos.length >= 5) {
                try {
                    series.add(new SerieDeTV(
                        datos[1].trim(),
                        Integer.parseInt(datos[2].trim()),
                        datos[3].trim(),
                        Integer.parseInt(datos[4].trim())
                    ));
                } catch (NumberFormatException e) {
                    System.out.println("✗ Error en datos de serie: " + Arrays.toString(datos));
                }
            }
        }
        return series;
    }
    
    private List<Documental> cargarDocumentales() {
        List<Documental> documentales = new ArrayList<>();
        List<String[]> datosDocumentales = persistencia.leerArchivoCSV("documentales.csv");
        
        for (String[] datos : datosDocumentales) {
            if (datos.length >= 5) {
                try {
                    documentales.add(new Documental(
                        datos[1].trim(),
                        Integer.parseInt(datos[2].trim()),
                        datos[3].trim(),
                        datos[4].trim()
                    ));
                } catch (NumberFormatException e) {
                    System.out.println("✗ Error en datos de documental: " + Arrays.toString(datos));
                }
            }
        }
        return documentales;
    }
    
    public List<actor> cargarActores(List<Pelicula> peliculas) {
        List<actor> actores = new ArrayList<>();
        List<String[]> datosActores = persistencia.leerArchivoCSV("actores.csv");
        
        for (String[] datos : datosActores) {
            if (datos.length >= 3) {
                try {
                    actor actor = new actor(datos[0].trim(), Integer.parseInt(datos[1].trim()));
                    asociarActorConPeliculas(actor, datos[2], peliculas);
                    actores.add(actor);
                } catch (NumberFormatException e) {
                    System.out.println("✗ Error en datos de actor: " + Arrays.toString(datos));
                }
            }
        }
        
        System.out.println("✓ Actores cargados: " + actores.size());
        return actores;
    }
    
    private void asociarActorConPeliculas(actor actor, String nombresPeliculas, List<Pelicula> peliculas) {
        String[] peliculasActor = nombresPeliculas.split(";");
        for (String nombrePelicula : peliculasActor) {
            for (Pelicula pelicula : peliculas) {
                if (pelicula.getTitulo().equalsIgnoreCase(nombrePelicula.trim())) {
                    actor.agregarPelicula(pelicula);
                    break;
                }
            }
        }
    }
    
    public List<Investigador> cargarInvestigadores(List<Documental> documentales) {
        List<Investigador> investigadores = new ArrayList<>();
        List<String[]> datosInvestigadores = persistencia.leerArchivoCSV("investigadores.csv");
        
        for (String[] datos : datosInvestigadores) {
            if (datos.length >= 3) {
                Investigador investigador = new Investigador(datos[0].trim(), datos[1].trim());
                asociarInvestigadorConDocumentales(investigador, datos[2], documentales);
                investigadores.add(investigador);
            }
        }
        
        System.out.println("✓ Investigadores cargados: " + investigadores.size());
        return investigadores;
    }
    
    private void asociarInvestigadorConDocumentales(Investigador investigador, String nombresDocumentales, List<Documental> documentales) {
        String[] documentalesInv = nombresDocumentales.split(";");
        for (String nombreDocumental : documentalesInv) {
            for (Documental documental : documentales) {
                if (documental.getTitulo().equalsIgnoreCase(nombreDocumental.trim())) {
                    investigador.agregarDocumental(documental);
                    break;
                }
            }
        }
    }
    
    public void guardarContenidosCSV(List<ContenidoAudiovisual> contenidos, String archivoSalida) {
        persistencia.guardarContenidosCSV(contenidos, archivoSalida);
    }
}