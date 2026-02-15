package com.gridnine.testing.service;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.filter.FlightFilter;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Процессор для применения фильтров к списку перелётов.
 * <p>
 * Предоставляет статический метод для фильтрации коллекции перелётов по заданному правилу.
 * </p>
 */
public final class FlightFilterProcessor {

    private FlightFilterProcessor() {
        // закрытый конструктор для предотвращения создания экземпляров
    }

    /**
     * Фильтрует предоставленный список перелётов с использованием заданного фильтра.
     *
     * @param flights список перелётов для фильтрации
     * @param filter  правило фильтрации
     * @return новый список, содержащий только те перелёты, которые удовлетворяют фильтру
     */
    public static List<Flight> filter(List<Flight> flights, FlightFilter filter) {
        return flights.stream()
                .filter(filter::test)
                .collect(Collectors.toList());
    }
}