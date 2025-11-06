package com.example.quijotedekrypton.repository;

import com.example.quijotedekrypton.models.Book;
import java.util.ArrayList;
import java.util.List;

public class MockRepository {
    public static List<Book> getBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("1", "Don Quijote de la Mancha", "Miguel de Cervantes", 1605, null, "La obra cumbre..."));
        books.add(new Book("2", "Novelas ejemplares", "Miguel de Cervantes", 1613, null, "Colección de..."));
        // agrega más ejemplos
        return books;
    }
}