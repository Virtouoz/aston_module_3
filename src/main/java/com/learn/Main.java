package com.learn;

import com.learn.adapter.LegacySystemAdapter;
import com.learn.builder.LibraryReport;
import com.learn.chain_responsibility.*;
import com.learn.decorator.PdfGeneratorWithWatermark;
import com.learn.object.Book;
import com.learn.object.Student;
import com.learn.proxy.PdfGeneratorLoggingProxy;
import com.learn.proxy_decorator.ExpensiveReportGenerator;
import com.learn.strategy.NoFineStrategy;
import com.learn.strategy.PrivilegedStudentFineStrategy;
import com.learn.strategy.StandardFineStrategy;

public class Main {
    public static void main(String[] args) {
        Book cleanCode = new Book("978-5-17-123456-7", "Чистый код", "Роберт Мартин");
        Book javaGuide = new Book("978-5-17-987654-3", "Java. Полное руководство", "Герберт Шилдт");

        // === Стратегия ===
        Student ivan = new Student("S001", "Иван Иванов", new StandardFineStrategy());
        Student maria = new Student("S002", "Мария Петрова", new PrivilegedStudentFineStrategy());

        System.out.println("Иван просрочил на 10 дней → штраф: " + ivan.calculateFine(10) + " руб.");
        System.out.println("Мария просрочила на 10 дней → штраф: " + maria.calculateFine(10) + " руб.");

        System.out.println("\nИван стал отличником — штрафы отменены!");
        ivan.setFineStrategy(new NoFineStrategy());
        System.out.println("Теперь Иван просрочил на 30 дней → штраф: " + ivan.calculateFine(30) + " руб.\n");

        // === Цепочка обязанностей ===
        BookIssueHandler issueChain = new AvailabilityHandler()
                .setNext(new BorrowLimitHandler())
                .setNext(new FinalIssueHandler());

        System.out.println("=== Процесс выдачи книг ===");
        issueChain.handleIssue(ivan, cleanCode);
        issueChain.handleIssue(maria, cleanCode);   // должна быть отклонена
        issueChain.handleIssue(maria, javaGuide);
        System.out.println();

        // === Builder ===
        LibraryReport report = new LibraryReport.Builder()
                .studentName(maria.getName())
                .booksBorrowed(maria.getBorrowedBooks().size())
                .totalFine(150.0)
                .reportType("Ежемесячный отчёт")
                .build();
        System.out.println(report);

        // === Прокси + Декоратор ===
        System.out.println("=== Генерация PDF-отчёта ===");
        ExpensiveReportGenerator generator = new PdfGeneratorWithWatermark(
                new PdfGeneratorLoggingProxy()
        );
        generator.generatePdfReport(maria);

        // === Адаптер ===
        System.out.println("\n=== Интеграция с легаси-системой ===");
        LegacySystemAdapter adapter = new LegacySystemAdapter();
        adapter.issueBook(ivan, cleanCode);
    }
}