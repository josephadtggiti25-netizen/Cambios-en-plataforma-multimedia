package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

//TIP Para <b>ejecutar</b> el código, presiona <shortcut actionId="Run"/> o
// haga clic en el icono <icon src="AllIcons.Actions.Execute"/> del margen.
public class Main {
    static ArrayList<Contenido> biblioteca = new ArrayList<>();
    static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));

    static void registrarPelicula() throws IOException {
        System.out.print("Título: ");
        String t = leer.readLine();
        System.out.print("Género: ");
        String g = leer.readLine();
        System.out.print("Duración: ");
        int d = Integer.parseInt(leer.readLine());
        System.out.print("Director: ");
        String dir = leer.readLine();
        biblioteca.add(new Pelicula(t, g, d, dir));
    }

    static void registrarSerie() throws IOException {
        System.out.print("Título: "); String t = leer.readLine();
        System.out.print("Género: "); String g = leer.readLine();
        System.out.print("Duración: "); int d = Integer.parseInt(leer.readLine());
        System.out.print("Temporadas: "); int temp = Integer.parseInt(leer.readLine());
        biblioteca.add(new Serie(t, g, d, temp));
    }

    static void registrarPodcast() throws IOException {
        System.out.print("Título: "); String t = leer.readLine();
        System.out.print("Género: "); String g = leer.readLine();
        System.out.print("Duración: "); int d = Integer.parseInt(leer.readLine());
        System.out.print("Presentador: "); String p = leer.readLine();
        biblioteca.add(new Podcast(t, g, d, p));
    }

    static void mostrarTodo() {
        for (Contenido c : biblioteca) {
            System.out.println(c);
            System.out.println("-----------------------");
        }
    }

    static void mostrarDetallado() {
        for (Contenido c : biblioteca) {
            System.out.println("--- DETALLES DEL CONTENIDO ---");
            System.out.println("Tipo: " + c.obtenerTipoContenido());
            System.out.println(c.toString());
            System.out.println(c.obtenerDatosParticulares());
            System.out.println("Episodios: " + c.numeroEpisodios());
            System.out.println("Tiempo total: " + c.getDuracion() + " min");
            System.out.println("-----------------------");
        }
    }

    static void reproducirContenido() throws IOException {
        System.out.print("Escribe el nombre del título a reproducir: ");
        String buscar = leer.readLine();
        for (Contenido c : biblioteca) {
            if (c.getTitulo().equalsIgnoreCase(buscar)) {
                c.reproducir();
                return;
            }
        }
        System.out.println("No se encontró el contenido.");
    }

    public static void main(String[] args) throws IOException {
        int op = 0;
        while (op != 7) {
            System.out.println("1. Película");
            System.out.println("2. Serie");
            System.out.println("3. Podcast");
            System.out.println("4. Mostrar todo");
            System.out.println("5. Mostrar detallado");
            System.out.println("6. Reproducir");
            System.out.println("7. Salir");
            System.out.print("Opción: ");
            op = Integer.parseInt(leer.readLine());
            switch (op) {
                case 1: registrarPelicula(); break;
                case 2: registrarSerie(); break;
                case 3: registrarPodcast(); break;
                case 4: mostrarTodo(); break;
                case 5: mostrarDetallado(); break;
                case 6: reproducirContenido(); break;
                case 7: System.out.println("Hasta la luego"); break;
            }
        }
    }
}