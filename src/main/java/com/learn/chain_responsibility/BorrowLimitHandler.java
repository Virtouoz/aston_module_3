package com.learn.chain_responsibility;

import com.learn.object.Book;
import com.learn.object.Student;

/**
 * Проверяет, не превышен ли лимит книг у студента (MAX_BOOKS = 5).
 */
public class BorrowLimitHandler extends BookIssueHandler {
    private static final int MAX_BOOKS = 5;

    @Override
    public boolean handleIssue(Student student, Book book) {
        if (student.getBorrowedBooks().size() >= MAX_BOOKS) {
            System.out.println(student.getName() + " уже взял максимум книг (" + MAX_BOOKS + ")");
            return false;
        }
        System.out.println("Лимит книг не превышен");
        return next == null || next.handleIssue(student, book);
    }
}