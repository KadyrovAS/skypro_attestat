package com.gridnine.testing.filter;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для фильтра {@link DepartureBeforeNowFilter}.
 */
class DepartureBeforeNowFilterTest {

    private final DepartureBeforeNowFilter filter = new DepartureBeforeNowFilter();

    @Test
    void testFlightWithAllSegmentsFuture_shouldBeKept() {
        LocalDateTime future = LocalDateTime.now().plusDays(1);
        Segment seg = new Segment(future, future.plusHours(2));
        Flight flight = new Flight(List.of(seg));
        assertTrue(filter.test(flight));
    }

    @Test
    void testFlightWithPastSegment_shouldBeExcluded() {
        LocalDateTime past = LocalDateTime.now().minusDays(1);
        Segment seg = new Segment(past, past.plusHours(2));
        Flight flight = new Flight(List.of(seg));
        assertFalse(filter.test(flight));
    }

    @Test
    void testFlightWithMixedSegments_shouldBeExcludedIfAnyPast() {
        LocalDateTime now = LocalDateTime.now();
        Segment past = new Segment(now.minusHours(1), now);
        Segment future = new Segment(now.plusHours(2), now.plusHours(4));
        Flight flight = new Flight(List.of(past, future));
        assertFalse(filter.test(flight));
    }
}