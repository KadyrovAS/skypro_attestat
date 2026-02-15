package com.gridnine.testing.filter;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.service.FlightHelper;
import java.time.LocalDateTime;

/**
 * Фильтр, исключающий перелёты, у которых хотя бы один сегмент вылетает раньше текущего момента.
 * <p>
 * Перелёт остаётся, только если все его сегменты отправляются не раньше текущего времени.
 * </p>
 */
public class DepartureBeforeNowFilter implements FlightFilter {

    @Override
    public boolean test(Flight flight) {
        // Оставляем те перелёты, у которых НЕТ вылетов раньше текущего момента
        return !FlightHelper.hasDepartureBefore(flight, LocalDateTime.now());
    }
}