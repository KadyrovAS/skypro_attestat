package com.gridnine.testing.service;

import com.gridnine.testing.model.Flight;
import com.gridnine.testing.model.Segment;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для утилитного класса {@link FlightHelper}.
 */
class FlightHelperTest {

    private final LocalDateTime now = LocalDateTime.now();

    @Test
    void hasDepartureBefore_shouldReturnTrueIfAnySegmentDepartsBefore() {
        Segment past = new Segment(now.minusDays(1), now);
        Segment future = new Segment(now.plusDays(1), now.plusDays(2));
        Flight flight = new Flight(List.of(past, future));
        assertTrue(FlightHelper.hasDepartureBefore(flight, now));
    }

    @Test
    void hasDepartureBefore_shouldReturnFalseIfAllDepartAfter() {
        Segment future1 = new Segment(now.plusHours(1), now.plusHours(3));
        Segment future2 = new Segment(now.plusHours(4), now.plusHours(6));
        Flight flight = new Flight(List.of(future1, future2));
        assertFalse(FlightHelper.hasDepartureBefore(flight, now));
    }

    @Test
    void hasArrivalBeforeDeparture_shouldReturnTrueIfAnySegmentInvalid() {
        Segment invalid = new Segment(now, now.minusHours(1));
        Flight flight = new Flight(List.of(invalid));
        assertTrue(FlightHelper.hasArrivalBeforeDeparture(flight));
    }

    @Test
    void hasArrivalBeforeDeparture_shouldReturnFalseIfAllSegmentsValid() {
        Segment valid1 = new Segment(now, now.plusHours(2));
        Segment valid2 = new Segment(now.plusHours(3), now.plusHours(5));
        Flight flight = new Flight(List.of(valid1, valid2));
        assertFalse(FlightHelper.hasArrivalBeforeDeparture(flight));
    }

    @Test
    void getTotalGroundTime_shouldReturnZeroForSingleSegment() {
        Segment seg = new Segment(now, now.plusHours(2));
        Flight flight = new Flight(List.of(seg));
        assertEquals(Duration.ZERO, FlightHelper.getTotalGroundTime(flight));
    }

    @Test
    void getTotalGroundTime_shouldCalculateCorrectly() {
        LocalDateTime base = LocalDateTime.now();
        Segment s1 = new Segment(base, base.plusHours(2));
        Segment s2 = new Segment(base.plusHours(3), base.plusHours(4));
        Segment s3 = new Segment(base.plusHours(6), base.plusHours(7));
        Flight flight = new Flight(List.of(s1, s2, s3));
        // земля между s1 и s2: 1 час, между s2 и s3: 2 часа -> всего 3 часа
        assertEquals(Duration.ofHours(3), FlightHelper.getTotalGroundTime(flight));
    }
}