package com.learn.builder;

import java.time.LocalDateTime;

/**
 * Immutable объект-отчёт по студенту.
 * Создаётся через Builder.
 */
public class LibraryReport {
    private final String studentName;
    private final int booksBorrowed;
    private final double totalFine;
    private final LocalDateTime generatedAt;
    private final String reportType;

    private LibraryReport(Builder builder) {
        this.studentName = builder.studentName;
        this.booksBorrowed = builder.booksBorrowed;
        this.totalFine = builder.totalFine;
        this.generatedAt = builder.generatedAt;
        this.reportType = builder.reportType;
    }

    @Override
    public String toString() {
        return "=== " + reportType + " ===\n" +
                "Студент: " + studentName + "\n" +
                "Книг на руках: " + booksBorrowed + "\n" +
                "Штраф: " + String.format("%.2f", totalFine) + " руб.\n" +
                "Сформирован: " + generatedAt + "\n";
    }

    public static class Builder {
        private String studentName;
        private int booksBorrowed;
        private double totalFine;
        private final LocalDateTime generatedAt = LocalDateTime.now();
        private String reportType = "Отчёт по студенту";

        public Builder studentName(String name) {
            this.studentName = name;
            return this;
        }

        public Builder booksBorrowed(int count) {
            this.booksBorrowed = count;
            return this;
        }

        public Builder totalFine(double fine) {
            this.totalFine = fine;
            return this;
        }

        public Builder reportType(String type) {
            this.reportType = type;
            return this;
        }

        public LibraryReport build() {
            return new LibraryReport(this);
        }
    }
}
