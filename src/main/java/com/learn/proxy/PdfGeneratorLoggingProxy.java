package com.learn.proxy;

import com.learn.object.Student;
import com.learn.proxy_decorator.ExpensiveReportGenerator;
import com.learn.proxy_decorator.RealPdfGenerator;

/**
 * Прокси: добавляет логирование и защиту от генерации отчёта,
 * если у студента слишком много книг на руках.
 */
public class PdfGeneratorLoggingProxy implements ExpensiveReportGenerator {
    private final RealPdfGenerator realGenerator = new RealPdfGenerator();

    @Override
    public void generatePdfReport(Student student) {
        if (student.getBorrowedBooks().size() > 10) {
            System.out.println("[Прокси] Отказ: слишком много книг у " + student.getName() + " — PDF не генерируем");
            return;
        }
        System.out.println("[Прокси] Логируем запрос на генерацию PDF...");
        realGenerator.generatePdfReport(student);
    }
}
