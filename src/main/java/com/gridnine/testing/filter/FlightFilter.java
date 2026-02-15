package com.gridnine.testing.filter;

import com.gridnine.testing.model.Flight;

/**
 * Функциональный интерфейс для правил фильтрации перелётов.
 * <p>
 * Реализации определяют предикат, который решает, должен ли перелёт
 * быть включён в результат после фильтрации.
 * </p>
 */
@FunctionalInterface
public interface FlightFilter {
    /**
     * Проверяет, удовлетворяет ли перелёт условию фильтра.
     *
     * @param flight проверяемый перелёт
     * @return {@code true}, если перелёт должен остаться, {@code false} если должен быть исключён
     */
    boolean test(Flight flight);
}