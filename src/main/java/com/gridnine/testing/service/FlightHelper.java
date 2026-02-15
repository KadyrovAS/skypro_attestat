package com.gridnine.testing.service;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Утилитный класс, предоставляющий вспомогательные методы для анализа перелётов.
 * <p>
 * Содержит статические методы для вычисления различных характеристик перелёта,
 * таких как время на земле, наличие некорректных сегментов и т.д.
 * </p>
 */
public final class FlightHelper {

    private FlightHelper() {
        // закрытый конструктор для предотвращения создания экземпляров
    }

    /**
     * Проверяет, есть ли среди сегментов перелёта такой, который вылетает раньше указанного момента.
     *
     * @param flight перелёт для проверки
     * @param moment момент времени для сравнения
     * @return {@code true}, если хотя бы один сегмент имеет дату вылета раньше {@code moment}
     */
    public static boolean hasDepartureBefore(Flight flight, LocalDateTime moment) {
        return flight.getSegments().stream()
                .anyMatch(segment -> segment.getDepartureDate().isBefore(moment));
    }

    /**
     * Проверяет, есть ли среди сегментов перелёта такой, у которого дата прилёта раньше даты вылета.
     *
     * @param flight перелёт для проверки
     * @return {@code true}, если хотя бы один сегмент некорректен (прилёт раньше вылета)
     */
    public static boolean hasArrivalBeforeDeparture(Flight flight) {
        return flight.getSegments().stream()
                .anyMatch(segment -> segment.getArrivalDate().isBefore(segment.getDepartureDate()));
    }

    /**
     * Вычисляет общее время, проведённое на земле между последовательными сегментами.
     * <p>
     * Для перелётов с менее чем двумя сегментами возвращает ноль.
     * </p>
     *
     * @param flight перелёт для анализа
     * @return общее время на земле в виде {@link Duration}
     */
    public static Duration getTotalGroundTime(Flight flight) {
        List<Segment> segments = flight.getSegments();
        if (segments.size() < 2) {
            return Duration.ZERO;
        }
        Duration total = Duration.ZERO;
        for (int i = 0; i < segments.size() - 1; i++) {
            LocalDateTime arrival = segments.get(i).getArrivalDate();
            LocalDateTime nextDeparture = segments.get(i + 1).getDepartureDate();
            total = total.plus(Duration.between(arrival, nextDeparture));
        }
        return total;
    }
}