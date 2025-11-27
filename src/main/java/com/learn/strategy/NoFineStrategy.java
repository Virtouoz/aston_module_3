package com.learn.strategy;

/**
 * Стратегия для отличников — штрафы полностью отменены.
 */
public class NoFineStrategy implements FineCalculationStrategy {
    @Override
    public double calculateFine(int daysOverdue) {
        return 0.0;
    }
}