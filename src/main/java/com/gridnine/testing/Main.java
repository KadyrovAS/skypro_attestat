package com.gridnine.testing;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.FlightBuilder;
import com.gridnine.testing.filter.*;
import com.gridnine.testing.service.FlightFilterProcessor;
import java.util.List;

/**
 * Главный класс для тестирования модуля фильтрации перелётов.
 * <p>
 * Получает тестовый набор перелётов из {@link FlightBuilder},
 * применяет каждый из трёх фильтров по отдельности и выводит результаты в консоль.
 * </p>
 */
public class Main {

    public static void main(String[] args) {
        List<Flight> allFlights = FlightBuilder.createFlights();

        System.out.println("===== Все перелёты =====");
        allFlights.forEach(System.out::println);

        // Фильтр 1: исключить вылеты до текущего момента
        FlightFilter filter1 = new DepartureBeforeNowFilter();
        List<Flight> result1 = FlightFilterProcessor.filter(allFlights, filter1);
        printFilterResult("Перелёты без вылетов раньше текущего времени", result1);

        // Фильтр 2: исключить сегменты с прилётом раньше вылета
        FlightFilter filter2 = new ArrivalBeforeDepartureFilter();
        List<Flight> result2 = FlightFilterProcessor.filter(allFlights, filter2);
        printFilterResult("Перелёты с корректными сегментами (прилёт после вылета)", result2);

        // Фильтр 3: исключить перелёты с временем на земле более 2 часов
        FlightFilter filter3 = new GroundTimeExceedsTwoHoursFilter();
        List<Flight> result3 = FlightFilterProcessor.filter(allFlights, filter3);
        printFilterResult("Перелёты с временем на земле ≤ 2 часа", result3);
    }

    private static void printFilterResult(String title, List<Flight> flights) {
        System.out.println("\n===== " + title + " =====");
        if (flights.isEmpty()) {
            System.out.println("Нет перелётов, удовлетворяющих условию.");
        } else {
            flights.forEach(System.out::println);
        }
    }
}