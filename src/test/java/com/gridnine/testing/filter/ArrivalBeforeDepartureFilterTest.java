package com.gridnine.testing.filter;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для фильтра {@link ArrivalBeforeDepartureFilter}.
 */
class ArrivalBeforeDepartureFilterTest {

    private final ArrivalBeforeDepartureFilter filter = new ArrivalBeforeDepartureFilter();

    @Test
    void testFlightWithValidSegments_shouldBeKept() {
        LocalDateTime dep = LocalDateTime.now();
        Segment seg = new Segment(dep, dep.plusHours(2));
        Flight flight = new Flight(List.of(seg));
        assertTrue(filter.test(flight));
    }

    @Test
    void testFlightWithInvalidSegment_shouldBeExcluded() {
        LocalDateTime dep = LocalDateTime.now();
        Segment seg = new Segment(dep, dep.minusHours(1));
        Flight flight = new Flight(List.of(seg));
        assertFalse(filter.test(flight));
    }

    @Test
    void testFlightWithMixedSegments_shouldBeExcludedIfAnyInvalid() {
        LocalDateTime now = LocalDateTime.now();
        Segment valid = new Segment(now, now.plusHours(2));
        Segment invalid = new Segment(now.plusHours(3), now.plusHours(2)); // прилёт раньше вылета
        Flight flight = new Flight(List.of(valid, invalid));
        assertFalse(filter.test(flight));
    }
}