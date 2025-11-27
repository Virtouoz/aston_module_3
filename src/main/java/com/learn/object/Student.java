package com.learn.object;

import com.learn.strategy.FineCalculationStrategy;
import com.learn.strategy.StandardFineStrategy;

import java.util.ArrayList;
import java.util.List;

/**
 * Представляет студента библиотеки.
 * Хранит информацию о взятых книгах и использует стратегию расчёта штрафа.
 */
public class Student {
    private final String id;
    private final String name;
    private final List<Book> borrowedBooks = new ArrayList<>();
    private FineCalculationStrategy fineStrategy;

    public Student(String id, String name, FineCalculationStrategy fineStrategy) {
        this.id = id;
        this.name = name;
        this.fineStrategy = fineStrategy;
    }

    public Student(String id, String name) {
        this(id, name, new StandardFineStrategy());
    }

    /**
     * Динамически меняет стратегию начисления штрафа (например, при смене статуса студента).
     */
    public void setFineStrategy(FineCalculationStrategy strategy) {
        this.fineStrategy = strategy;
        System.out.println(name + " теперь имеет другой режим штрафов");
    }

    public double calculateFine(int daysOverdue) {
        return fineStrategy.calculateFine(daysOverdue);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Book> getBorrowedBooks() {
        return borrowedBooks;
    }

    public void addBorrowedBook(Book book) {
        borrowedBooks.add(book);
    }

    @Override
    public String toString() {
        return String.format("Студент: %s (ID: %s)", name, id);
    }
}