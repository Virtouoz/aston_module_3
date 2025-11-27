package com.learn.strategy;

/**
 * Стандартная стратегия: 50 рублей за каждый день просрочки (standardFine).
 */
public class StandardFineStrategy implements FineCalculationStrategy {
    @Override
    public double calculateFine(int daysOverdue) {
        double standardFine = 50.0d;
        return daysOverdue <= 0 ? 0 : daysOverdue * standardFine;
    }
}