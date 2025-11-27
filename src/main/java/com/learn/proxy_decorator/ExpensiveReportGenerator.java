package com.learn.proxy_decorator;

import com.learn.object.Student;

/**
 * Интерфейс для генерации тяжёлого PDF-отчёта.
 * Реальная генерация — дорогая операция.
 */
public interface ExpensiveReportGenerator {
    void generatePdfReport(Student student);
}