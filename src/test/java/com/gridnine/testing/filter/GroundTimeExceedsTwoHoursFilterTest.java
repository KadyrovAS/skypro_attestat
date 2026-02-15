package com.gridnine.testing.filter;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для фильтра {@link GroundTimeExceedsTwoHoursFilter}.
 */
class GroundTimeExceedsTwoHoursFilterTest {

    private final GroundTimeExceedsTwoHoursFilter filter = new GroundTimeExceedsTwoHoursFilter();

    @Test
    void testFlightWithGroundTimeLessThanTwoHours_shouldBeKept() {
        LocalDateTime base = LocalDateTime.now();
        Segment s1 = new Segment(base, base.plusHours(2));
        Segment s2 = new Segment(base.plusHours(3), base.plusHours(5)); // земля 1 час
        Flight flight = new Flight(List.of(s1, s2));
        assertTrue(filter.test(flight));
    }

    @Test
    void testFlightWithGroundTimeExactlyTwoHours_shouldBeKept() {
        LocalDateTime base = LocalDateTime.now();
        Segment s1 = new Segment(base, base.plusHours(2));
        Segment s2 = new Segment(base.plusHours(4), base.plusHours(6)); // земля 2 часа
        Flight flight = new Flight(List.of(s1, s2));
        assertTrue(filter.test(flight));
    }

    @Test
    void testFlightWithGroundTimeMoreThanTwoHours_shouldBeExcluded() {
        LocalDateTime base = LocalDateTime.now();
        Segment s1 = new Segment(base, base.plusHours(2));
        Segment s2 = new Segment(base.plusHours(5), base.plusHours(7)); // земля 3 часа
        Flight flight = new Flight(List.of(s1, s2));
        assertFalse(filter.test(flight));
    }

    @Test
    void testFlightWithMultipleSegmentsSumExceeding_shouldBeExcluded() {
        LocalDateTime base = LocalDateTime.now();
        Segment s1 = new Segment(base, base.plusHours(2));
        Segment s2 = new Segment(base.plusHours(3), base.plusHours(4)); // земля 1ч
        Segment s3 = new Segment(base.plusHours(6), base.plusHours(7)); // земля 2ч (итого 3ч)
        Flight flight = new Flight(List.of(s1, s2, s3));
        assertFalse(filter.test(flight));
    }

    @Test
    void testSingleSegmentFlight_shouldBeKept() {
        LocalDateTime base = LocalDateTime.now();
        Segment s = new Segment(base, base.plusHours(2));
        Flight flight = new Flight(List.of(s));
        assertTrue(filter.test(flight));
    }
}