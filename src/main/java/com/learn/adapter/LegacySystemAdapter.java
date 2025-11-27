package com.learn.adapter;

import com.learn.object.Book;
import com.learn.object.Student;

/**
 * Адаптер, приводящий наш современный интерфейс к интерфейсу старой системы.
 */
public class LegacySystemAdapter {
    private final LegacyLibrarySystem legacy = new LegacyLibrarySystem();

    public void issueBook(Student student, Book book) {
        legacy.issueBookToStudent(student.getId(), book.getIsbn());
    }
}