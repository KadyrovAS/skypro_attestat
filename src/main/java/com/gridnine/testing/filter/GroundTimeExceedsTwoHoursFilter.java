package com.gridnine.testing.filter;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.service.FlightHelper;
import java.time.Duration;

/**
 * Фильтр, исключающий перелёты, у которых общее время на земле между сегментами
 * превышает два часа (120 минут).
 * <p>
 * Перелёт остаётся, если общее время на земле ≤ 2 часа.
 * </p>
 */
public class GroundTimeExceedsTwoHoursFilter implements FlightFilter {

    private static final Duration MAX_GROUND_TIME = Duration.ofHours(2);

    @Override
    public boolean test(Flight flight) {
        Duration groundTime = FlightHelper.getTotalGroundTime(flight);
        return groundTime.compareTo(MAX_GROUND_TIME) <= 0;
    }
}