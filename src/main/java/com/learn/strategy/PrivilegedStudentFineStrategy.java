package com.learn.strategy;

/**
 * Льготная стратегия: первые 3 дня бесплатно (freeDays), потом 30 руб/день (privilegedFine).
 */
public class PrivilegedStudentFineStrategy implements FineCalculationStrategy {
    @Override
    public double calculateFine(int daysOverdue) {
        double privilegedFine = 30.0d;
        int freeDays = 3;
        if (daysOverdue <= freeDays) return 0;
        return (daysOverdue - freeDays) * privilegedFine;
    }
}