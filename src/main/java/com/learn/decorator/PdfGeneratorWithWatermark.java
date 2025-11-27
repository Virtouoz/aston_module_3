package com.learn.decorator;

import com.learn.object.Student;
import com.learn.proxy_decorator.ExpensiveReportGenerator;

/**
 * Декоратор: добавляет водяной знак к уже сгенерированному PDF.
 */
public class PdfGeneratorWithWatermark implements ExpensiveReportGenerator {
    private final ExpensiveReportGenerator wrapped;

    public PdfGeneratorWithWatermark(ExpensiveReportGenerator wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public void generatePdfReport(Student student) {
        wrapped.generatePdfReport(student);
        System.out.println("[Декоратор] Добавлен водяной знак 'БИБЛИОТЕКА БГУИР' на PDF");
    }
}