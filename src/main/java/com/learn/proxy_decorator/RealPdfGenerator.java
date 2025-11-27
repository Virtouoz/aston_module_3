package com.learn.proxy_decorator;

import com.learn.object.Student;

public class RealPdfGenerator implements ExpensiveReportGenerator {
    @Override
    public void generatePdfReport(Student student) {
        System.out.println("[Тяжёлая операция] Генерация PDF-отчёта для " + student.getName() + "... (долго и дорого)");
    }
}