package com.learn.adapter;

/**
 * Устаревшая (legacy) система библиотеки.
 * Имеет неудобный интерфейс, который мы не можем изменить.
 */
public class LegacyLibrarySystem {
    public void issueBookToStudent(String studentId, String bookIsbn) {
        System.out.println("[Легаси] Выдача книги " + bookIsbn + " студенту с ID " + studentId);
    }
}
