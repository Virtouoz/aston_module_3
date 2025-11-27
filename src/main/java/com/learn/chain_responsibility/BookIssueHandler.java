package com.learn.chain_responsibility;

import com.learn.object.Book;
import com.learn.object.Student;

/**
 * Базовый класс цепочки обязанностей для обработки запроса на выдачу книги.
 * Каждый обработчик проверяет своё условие и передаёт дальше, если всё ОК.
 */
public abstract class BookIssueHandler {
    protected BookIssueHandler next;

    /**
     * Устанавливает следующий обработчик в цепочке.
     * Возвращает следующий обработчик для удобства цепного вызова.
     */
    public BookIssueHandler setNext(BookIssueHandler next) {
        this.next = next;
        return next;
    }

    /**
     * Обрабатывает запрос на выдачу книги.
     *
     * @return true — если книга успешно выдана (или может быть выдана дальше по цепочке)
     */
    public abstract boolean handleIssue(Student student, Book book);
}