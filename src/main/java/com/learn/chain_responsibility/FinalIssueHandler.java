package com.learn.chain_responsibility;

import com.learn.object.Book;
import com.learn.object.Student;

/**
 * Финальный обработчик — фактически выдаёт книгу.
 */
public class FinalIssueHandler extends BookIssueHandler {

    @Override
    public boolean handleIssue(Student student, Book book) {
        book.setAvailable(false);
        student.addBorrowedBook(book);
        System.out.println("Книга " + book + " успешно выдана " + student.getName());
        return true;
    }
}