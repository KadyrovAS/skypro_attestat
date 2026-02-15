package com.gridnine.testing.filter;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.service.FlightHelper;

/**
 * Фильтр, исключающий перелёты, содержащие сегменты с датой прилёта раньше даты вылета.
 * <p>
 * Перелёт остаётся, только если все его сегменты имеют корректные даты (прилёт после вылета).
 * </p>
 */
public class ArrivalBeforeDepartureFilter implements FlightFilter {

    @Override
    public boolean test(Flight flight) {
        return !FlightHelper.hasArrivalBeforeDeparture(flight);
    }
}