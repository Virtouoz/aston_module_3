package com.learn.strategy;

/**
 * Стратегия расчёта штрафа за просрочку возврата книги.
 * Позволяет гибко менять правила для разных категорий студентов.
 */
public interface FineCalculationStrategy {
    /**
     * Рассчитывает штраф в рублях за указанное количество дней просрочки.
     *
     * @param daysOverdue количество дней просрочки (может быть <= 0)
     * @return сумма штрафа в рублях
     */
    double calculateFine(int daysOverdue);
}