package com.learn.chain_responsibility;

import com.learn.object.Book;
import com.learn.object.Student;

/**
 * Проверяет, не превышен ли лимит книг у студента (maxBooks = 5).
 */
public class BorrowLimitHandler extends BookIssueHandler {

    @Override
    public boolean handleIssue(Student student, Book book) {
        int maxBooks = 5;
        if (student.getBorrowedBooks().size() >= maxBooks) {
            System.out.println(student.getName() + " уже взял максимум книг (" + maxBooks + ")");
            return false;
        }
        System.out.println("Лимит книг не превышен");
        return next == null || next.handleIssue(student, book);
    }
}