package com.aluracursos.LiterAlura;

import com.aluracursos.LiterAlura.principal.Menu;
import com.aluracursos.LiterAlura.repositorio.AutorRepositorio;
import com.aluracursos.LiterAlura.repositorio.LibroRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiterAluraApplication implements CommandLineRunner {

    @Autowired
    private LibroRepositorio libroRepositorio;

    @Autowired
    private AutorRepositorio autorRepositorio;

    public static void main(String[] args) {
        SpringApplication.run(LiterAluraApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Menu menu = new Menu(autorRepositorio, libroRepositorio);
        menu.mostrarMenu();
    }
}
