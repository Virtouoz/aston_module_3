package com.learn.chain_responsibility;

import com.learn.object.Book;
import com.learn.object.Student;

/**
 * Проверяет, доступна ли книга для выдачи.
 */
public class AvailabilityHandler extends BookIssueHandler {
    @Override
    public boolean handleIssue(Student student, Book book) {
        if (!book.isAvailable()) {
            System.out.println("Книга " + book + " уже выдана");
            return false;
        }
        System.out.println("Книга " + book + " доступна");
        return next == null || next.handleIssue(student, book);
    }
}
