/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.mlopsapi.dao;

import com.example.mlopsapi.model.Book;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    private static List<Book> books = new ArrayList<>();

    static {
        
        books.add(new Book(1, "Java Programming", "Biniam Araya", 2025));
        books.add(new Book(2, "Web Development", "Abel Tesfaye", 2026));
    }

    public List<Book> getAllBooks() {
        return books;
    }

}