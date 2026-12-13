package com.library.service;

import com.library.model.Book;
import com.library.model.LibraryItem;
import java.util.ArrayList;
import java.util.List;

// Manages the collection; the GUI only calls these methods
public class Library {
    private ArrayList<LibraryItem> items = new ArrayList<>();
    private int nextId = 1;

    // Give each new item a unique id
    public String nextId() {
        return String.valueOf(nextId++);
    }

    public void add(LibraryItem item) {
        items.add(item);
    }

    public void remove(LibraryItem item) {
        items.remove(item);
    }

    // Update a book; undo everything if any value is invalid
    public void updateBook(Book book, String title, String author, int year, String genre) {
        String oldTitle = book.getTitle();
        String oldAuthor = book.getAuthor();
        int oldYear = book.getYear();
        String oldGenre = book.getGenre();

        try {
            book.setTitle(title);
            book.setAuthor(author);
            book.setYear(year);
            book.setGenre(genre);
        } catch (IllegalArgumentException ex) {
            // Restore the old values so the book isn't half-edited
            book.setTitle(oldTitle);
            book.setAuthor(oldAuthor);
            book.setYear(oldYear);
            book.setGenre(oldGenre);
            throw ex; // let the GUI show the error
        }
    }

    // Return a copy so the GUI can't change the real list
    public List<LibraryItem> getAll() {
        return new ArrayList<>(items);
    }

    // Match the keyword against title or author (case-insensitive)
    public List<LibraryItem> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return new ArrayList<>(items);

        String k = keyword.trim().toLowerCase();
        List<LibraryItem> result = new ArrayList<>();

        for (LibraryItem item : items) {
            boolean matchTitle = item.getTitle().toLowerCase().contains(k);
            boolean matchAuthor = (item instanceof Book b) && b.getAuthor().toLowerCase().contains(k);
            if (matchTitle || matchAuthor) {
                result.add(item);
            }
        }
        return result;
    }
}