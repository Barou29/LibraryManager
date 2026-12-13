package com.library.model;

public interface Borrowable {
    void borrow(String name);
    void returnBook();
    boolean isBorrowed();
}
