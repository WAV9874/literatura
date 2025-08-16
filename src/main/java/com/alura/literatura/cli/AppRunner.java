package com.alura.literatura.cli;

import com.alura.literatura.domain.Author;
import com.alura.literatura.domain.Book;
import com.alura.literatura.service.LibraryService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
@Profile("!test")  // evita ejecutar el menú cuando corras tests
public class AppRunner implements CommandLineRunner {
    private final LibraryService service;
    public AppRunner(LibraryService service) { this.service = service; }

    @Override public void run(String... args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("""
                \n=== LiterAlura ===
                1) Buscar libro por título y guardar (toma el primero)
                2) Listar TODOS los libros
                3) Listar AUTORES
                4) Listar autores VIVOS en un año
                5) Listar libros por IDIOMA (en, es, pt, fr, ...)
                6) Cantidad de libros por idioma (en & es)
                7) Top 10 por descargas
                0) Salir
            """);
            System.out.print("Opción: ");
            String op = sc.nextLine().trim();

            try {
                switch (op) {
                    case "1" -> {
                        System.out.print("Título a buscar: ");
                        String title = sc.nextLine();
                        System.out.println(service.searchAndSaveFirstByTitle(title));
                    }
                    case "2" -> service.listAllBooks().forEach(b -> System.out.println("- " + b));
                    case "3" -> service.listAllAuthors().forEach(a -> System.out.println("- " + a));
                    case "4" -> {
                        System.out.print("Año: ");
                        int year = Integer.parseInt(sc.nextLine());
                        service.listAliveInYear(year).forEach(a -> System.out.println("- " + a.getName()));
                    }
                    case "5" -> {
                        System.out.print("Idioma (ej: es): ");
                        String lang = sc.nextLine();
                        service.listByLanguage(lang).forEach(b -> System.out.println("- " + b));
                    }
                    case "6" -> {
                        System.out.println("en: " + service.countByLanguage("en"));
                        System.out.println("es: " + service.countByLanguage("es"));
                    }
                    case "7" -> service.top10().forEach(b -> System.out.println("- " + b));
                    case "0" -> { System.out.println("¡Hasta luego!"); return; }
                    default -> System.out.println("Opción inválida.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

