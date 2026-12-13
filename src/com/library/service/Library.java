package com.library.service;

import com.library.model.Book;
import com.library.model.LibraryItem;
import java.util.ArrayList;
import java.util.List;

public class Library {
    private ArrayList<LibraryItem> items = new ArrayList<>();
    private int nextId = 1;

    public String nextId() {
        return String.valueOf(nextId++);
    }

    public void add(LibraryItem item) {
        items.add(item);
    }

    public void remove(int index) {
        items.remove(index);
    }

    public void updateBook(Book book, String title, String author, int year, String genre) {
        book.setTitle(title);
        book.setAuthor(author);
        book.setYear(year);
        book.setGenre(genre);
    }

    public List<LibraryItem> getAll() {
        return items;
    }

    public List<LibraryItem> search(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) return items;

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
