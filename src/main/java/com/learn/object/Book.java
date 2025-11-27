package com.learn.object;

/**
 * Представляет книгу в библиотеке.
 * Содержит ISBN, название, автора и статус доступности.
 */
public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private boolean available = true;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return String.format("%s — %s (ISBN: %s)", title, author, isbn);
    }
}