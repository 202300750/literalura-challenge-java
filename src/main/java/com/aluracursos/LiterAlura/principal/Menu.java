package com.aluracursos.LiterAlura.principal;

import com.aluracursos.LiterAlura.modelo.Autor;
import com.aluracursos.LiterAlura.modelo.Libro;
import com.aluracursos.LiterAlura.modelo.RespuestaGutendex;
import com.aluracursos.LiterAlura.repositorio.AutorRepositorio;
import com.aluracursos.LiterAlura.repositorio.LibroRepositorio;
import com.aluracursos.LiterAlura.service.api.ConvierteDatos;
import com.aluracursos.LiterAlura.service.api.GutendexService;

import java.util.List;
import java.util.Scanner;

public class Menu {

    private final AutorRepositorio autorRepositorio;
    private final LibroRepositorio libroRepositorio;
    private final Scanner scanner = new Scanner(System.in);
    private final GutendexService consumoAPI = new GutendexService();
    private final ConvierteDatos conversor = new ConvierteDatos();

    public Menu(AutorRepositorio autorRepositorio, LibroRepositorio libroRepositorio) {
        this.autorRepositorio = autorRepositorio;
        this.libroRepositorio = libroRepositorio;
    }

    public void mostrarMenu() {
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("""
                    ============================
                    LITERALURA
                    ============================
                    1 - Buscar libro por título
                    2 - Listar libros registrados
                    3 - Listar libros por idioma
                    4 - Listar autores registrados
                    5 - Listar autores vivos en un año
                    0 - Salir
                    ============================
                    """);

            try {
                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {
                    case 1 -> buscarLibro();
                    case 2 -> listarLibros();
                    case 3 -> listarLibrosPorIdioma();
                    case 4 -> listarAutores();
                    case 5 -> listarAutoresVivosPorAnio();
                    case 0 -> System.out.println("Saliendo del programa...");
                    default -> System.out.println("Opción inválida");
                }
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido");
            }
        }
    }

    private void buscarLibro() {
        System.out.print("Ingrese el título del libro: ");
        String titulo = scanner.nextLine();

        String url = "https://gutendex.com/books/?search=" + titulo.replace(" ", "%20");

        try {
            String json = consumoAPI.obtenerDatos(url);
            RespuestaGutendex respuesta = conversor.obtenerDatos(json, RespuestaGutendex.class);

            if (respuesta.getLibros().isEmpty()) {
                System.out.println("No se encontraron libros con ese título.");
                return;
            }

            Libro libro = respuesta.getLibros().get(0);

            // ===== AUTOR =====
            Autor autorApi = libro.getAutor();

            Autor autorFinal = autorRepositorio
                    .findByNameIgnoreCase(autorApi.getName())
                    .orElseGet(() -> autorRepositorio.save(autorApi));

            libro.setAutor(autorFinal);

            // ===== EVITAR DUPLICADOS =====
            var libroExistente = libroRepositorio.findByTituloIgnoreCase(libro.getTitulo());

            if (libroExistente.isPresent()) {
                System.out.println("El libro ya está registrado:");
                System.out.println(libroExistente.get());
            } else {
                libroRepositorio.save(libro);
                System.out.println("Libro guardado exitosamente:");
                System.out.println(libro);
            }

        } catch (Exception e) {
            System.out.println("Error al buscar o guardar el libro: " + e.getMessage());
        }
    }

    private void listarLibros() {
        var libros = libroRepositorio.findAll();

        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
            return;
        }

        libros.forEach(System.out::println);
    }

    private void listarLibrosPorIdioma() {
        System.out.print("Ingrese el idioma (ej: es, en, fr, pt): ");
        String idioma = scanner.nextLine().toLowerCase();

        List<Libro> libros = libroRepositorio.findByIdiomaIgnoreCase(idioma);

        if (libros.isEmpty()) {
            System.out.println("No se encontraron libros en ese idioma.");
            return;
        }

        // ✅ Mostrar cantidad de libros
        System.out.println("Cantidad de libros en idioma '" + idioma + "': " + libros.size());
        System.out.println("Listado de libros:");
        libros.forEach(System.out::println);
    }

    private void listarAutores() {
        var autores = autorRepositorio.findAll();

        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados.");
            return;
        }

        autores.forEach(System.out::println);
    }

    private void listarAutoresVivosPorAnio() {
        System.out.print("Ingrese el año: ");
        int anio;
        try {
            anio = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Año inválido.");
            return;
        }

        var autoresVivos = autorRepositorio
                .findByAnioNacimientoLessThanEqualAndAnioFallecimientoGreaterThanEqual(anio, anio);

        var autoresSinFallecimiento = autorRepositorio
                .findByAnioNacimientoLessThanEqualAndAnioFallecimientoIsNull(anio);

        autoresVivos.addAll(autoresSinFallecimiento);

        if (autoresVivos.isEmpty()) {
            System.out.println("No se encontraron autores vivos en ese año.");
            return;
        }

        System.out.println("\n✍ Autores vivos en el año " + anio + ":\n");
        autoresVivos.forEach(System.out::println);
    }
}
