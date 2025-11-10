import database.Database;
import models.*;
import org.junit.Assert;
import org.junit.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;

/**
 * DatabaseTests
 *
 * JUnit test suite for all models and database operations in the theater
 * booking system.
 * Covers seat, chart, reservation, event, timeslot, payment, pricing, and
 * persistence logic.
 *
 * @author Charles C (chin134)
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public class DatabaseTests {

    // Makes sure Seat getters and setters work
    @Test
    public void testSeatBasics() {
        Seat seat = new Seat("A1", "A1", "PREMIUM", 0, 1, "AVAILABLE");
        Assert.assertEquals("A1", seat.getId());
        Assert.assertEquals("PREMIUM", seat.getCategory());
        Assert.assertEquals("AVAILABLE", seat.getStatus());

        seat.setStatus("RESERVED");
        Assert.assertEquals("RESERVED", seat.getStatus());
    }

    // Makes sure SeatingChart counts available seats correctly
    @Test
    public void testSeatingChartAvailability() {
        UUID chartId = UUID.randomUUID();
        SeatingChart chart = new SeatingChart(chartId, "GRID", 3, 4, "Test Chart");

        // Add seats to the 2D array
        for (int r = 0; r < 3; r++) {
            char row = (char) ('A' + r);
            for (int c = 0; c < 4; c++) {
                String id = row + Integer.toString(c + 1);
                chart.setSeat(r, c, new Seat(id, id, "STANDARD", r, c, "AVAILABLE"));
            }
        }

        Assert.assertEquals(12, chart.getAvailableSeats().size());
    }

    // Makes sure Reservation doesn't let people mess with its seat list
    @Test
    public void testReservationDefensiveCopies() {
        UUID rid = UUID.randomUUID();
        UUID uid = UUID.randomUUID();
        UUID tid = UUID.randomUUID();
        List<String> ids = new ArrayList<>(Arrays.asList("A1", "A2"));
        Reservation r = new Reservation(rid, uid, tid, ids, 2, new BigDecimal("20.00"), "BOOKED", Instant.now());

        // Try to mess with the original list - reservation shouldn't change
        ids.add("A3");
        Assert.assertEquals(2, r.getSeatIds().size());

        // Try to mess with the returned list - reservation shouldn't change
        List<String> out1 = r.getSeatIds();
        out1.add("A4");
        Assert.assertEquals(2, r.getSeatIds().size());

        // Try to mess with a new list we're setting - reservation should copy it
        List<String> ids2 = new ArrayList<>(Collections.singletonList("B1"));
        r.setSeatIds(ids2);
        ids2.add("B2");
        Assert.assertEquals(1, r.getSeatIds().size());
    }

    // Makes sure Events and Timeslots link up correctly
    @Test
    public void testEventTimeslotLink() {
        UUID eventId = UUID.randomUUID();
        Event e = new Event(eventId, "Show", "Desc", LocalDate.now(), LocalDate.now().plusDays(1));
        UUID chartId = UUID.randomUUID();
        Timeslot t = new Timeslot(UUID.randomUUID(), eventId, LocalDate.now(), LocalTime.NOON, 120, chartId);
        Assert.assertEquals(e.getId(), t.getEventId());
    }

    // Tests the bookSeats core function
    @Test
    public void testDatabaseBookSeats() {
        Database db = new Database("test.dat");

        // Set up a seating chart with 4 seats
        UUID chartId = UUID.randomUUID();
        SeatingChart chart = new SeatingChart(chartId, "GRID", 2, 2, "Test");
        chart.setSeat(0, 0, new Seat("A1", "A1", "STANDARD", 0, 0, "AVAILABLE"));
        chart.setSeat(0, 1, new Seat("A2", "A2", "STANDARD", 0, 1, "AVAILABLE"));
        chart.setSeat(1, 0, new Seat("B1", "B1", "STANDARD", 1, 0, "AVAILABLE"));
        chart.setSeat(1, 1, new Seat("B2", "B2", "STANDARD", 1, 1, "AVAILABLE"));
        db.upsertSeatingChart(chart);

        // Set up a timeslot that uses this chart
        UUID timeslotId = UUID.randomUUID();
        Timeslot slot = new Timeslot(timeslotId, UUID.randomUUID(), LocalDate.now(), LocalTime.NOON, 120, chartId);
        db.upsertTimeslot(slot);

        // Book 2 seats
        UUID userId = UUID.randomUUID();
        Reservation res = db.bookSeats(userId, timeslotId, Arrays.asList("A1", "A2"));

        Assert.assertEquals(userId, res.getUserId());
        Assert.assertEquals(timeslotId, res.getTimeslotId());
        Assert.assertEquals(2, res.getSeatIds().size());
        Assert.assertEquals("BOOKED", res.getStatus());
    }

    // Tests the cancelReservation core function
    @Test
    public void testDatabaseCancelReservation() {
        Database db = new Database("test.dat");

        // Set up chart and timeslot
        UUID chartId = UUID.randomUUID();
        SeatingChart chart = new SeatingChart(chartId, "GRID", 1, 2, "Test");
        chart.setSeat(0, 0, new Seat("A1", "A1", "STANDARD", 0, 0, "AVAILABLE"));
        chart.setSeat(0, 1, new Seat("A2", "A2", "STANDARD", 0, 1, "AVAILABLE"));
        db.upsertSeatingChart(chart);

        UUID timeslotId = UUID.randomUUID();
        Timeslot slot = new Timeslot(timeslotId, UUID.randomUUID(), LocalDate.now(), LocalTime.NOON, 120, chartId);
        db.upsertTimeslot(slot);

        // Book seats
        Reservation res = db.bookSeats(UUID.randomUUID(), timeslotId, Arrays.asList("A1", "A2"));

        // Cancel it
        boolean cancelled = db.cancelReservation(res.getId());
        Assert.assertTrue(cancelled);
    }

    // Tests the getAvailableSeats core function
    @Test
    public void testDatabaseGetAvailableSeats() {
        Database db = new Database("test.dat");

        // Set up chart with 4 seats
        UUID chartId = UUID.randomUUID();
        SeatingChart chart = new SeatingChart(chartId, "GRID", 2, 2, "Test");
        chart.setSeat(0, 0, new Seat("A1", "A1", "STANDARD", 0, 0, "AVAILABLE"));
        chart.setSeat(0, 1, new Seat("A2", "A2", "STANDARD", 0, 1, "AVAILABLE"));
        chart.setSeat(1, 0, new Seat("B1", "B1", "STANDARD", 1, 0, "AVAILABLE"));
        chart.setSeat(1, 1, new Seat("B2", "B2", "STANDARD", 1, 1, "AVAILABLE"));
        db.upsertSeatingChart(chart);

        UUID timeslotId = UUID.randomUUID();
        Timeslot slot = new Timeslot(timeslotId, UUID.randomUUID(), LocalDate.now(), LocalTime.NOON, 120, chartId);
        db.upsertTimeslot(slot);

        // Before booking: 4 available
        List<Seat> beforeBooking = db.getAvailableSeats(timeslotId);
        Assert.assertEquals(4, beforeBooking.size());

        // Book 2 seats
        db.bookSeats(UUID.randomUUID(), timeslotId, Arrays.asList("A1", "A2"));

        // After booking: 2 available
        List<Seat> afterBooking = db.getAvailableSeats(timeslotId);
        Assert.assertEquals(2, afterBooking.size());
    }

    // Tests pricing for STANDARD seats ($10)
    @Test
    public void testDatabasePricingStandard() {
        Database db = new Database("test.dat");

        UUID chartId = UUID.randomUUID();
        SeatingChart chart = new SeatingChart(chartId, "GRID", 1, 1, "Test");
        chart.setSeat(0, 0, new Seat("A1", "A1", "STANDARD", 0, 0, "AVAILABLE"));
        db.upsertSeatingChart(chart);

        UUID timeslotId = UUID.randomUUID();
        Timeslot slot = new Timeslot(timeslotId, UUID.randomUUID(), LocalDate.now(), LocalTime.NOON, 120, chartId);
        db.upsertTimeslot(slot);

        Reservation res = db.bookSeats(UUID.randomUUID(), timeslotId, Arrays.asList("A1"));
        Assert.assertEquals(new BigDecimal("10.00"), res.getPriceTotal());
    }

    // Tests pricing for PREMIUM seats ($15)
    @Test
    public void testDatabasePricingPremium() {
        Database db = new Database("test.dat");

        UUID chartId = UUID.randomUUID();
        SeatingChart chart = new SeatingChart(chartId, "GRID", 1, 1, "Test");
        chart.setSeat(0, 0, new Seat("A1", "A1", "PREMIUM", 0, 0, "AVAILABLE"));
        db.upsertSeatingChart(chart);

        UUID timeslotId = UUID.randomUUID();
        Timeslot slot = new Timeslot(timeslotId, UUID.randomUUID(), LocalDate.now(), LocalTime.NOON, 120, chartId);
        db.upsertTimeslot(slot);

        Reservation res = db.bookSeats(UUID.randomUUID(), timeslotId, Arrays.asList("A1"));
        Assert.assertEquals(new BigDecimal("15.00"), res.getPriceTotal());
    }

    // Tests pricing for mixed STANDARD and PREMIUM seats
    @Test
    public void testDatabasePricingMixed() {
        Database db = new Database("test.dat");

        UUID chartId = UUID.randomUUID();
        SeatingChart chart = new SeatingChart(chartId, "GRID", 1, 3, "Test");
        chart.setSeat(0, 0, new Seat("A1", "A1", "STANDARD", 0, 0, "AVAILABLE"));
        chart.setSeat(0, 1, new Seat("A2", "A2", "PREMIUM", 0, 1, "AVAILABLE"));
        chart.setSeat(0, 2, new Seat("A3", "A3", "STANDARD", 0, 2, "AVAILABLE"));
        db.upsertSeatingChart(chart);

        UUID timeslotId = UUID.randomUUID();
        Timeslot slot = new Timeslot(timeslotId, UUID.randomUUID(), LocalDate.now(), LocalTime.NOON, 120, chartId);
        db.upsertTimeslot(slot);

        // Book: 2 standard ($10 each) + 1 premium ($15) = $35
        Reservation res = db.bookSeats(UUID.randomUUID(), timeslotId, Arrays.asList("A1", "A2", "A3"));
        Assert.assertEquals(new BigDecimal("35.00"), res.getPriceTotal());
    }

    // Tests that the Loeb Playhouse balcony seating chart is created correctly
    @Test
    public void testLoebPlayhouseBalconyCreation() {
        SeatingChart balcony = SeatingChart.createLoebPlayhouseBalcony();

        // Check basic properties
        Assert.assertEquals("LOEB_PLAYHOUSE_BALCONY", balcony.getLayoutType());
        Assert.assertEquals("Loeb Playhouse Balcony", balcony.getName());
        Assert.assertEquals(13, balcony.getRows()); // AA through NN (13 rows)

        // Verify balcony has seats
        Assert.assertTrue(balcony.getAvailableSeats().size() > 0);

        // Check that a specific balcony seat exists and has correct category
        Seat balconySeat = balcony.findSeatById("AA1");
        Assert.assertNotNull(balconySeat);
        Assert.assertEquals("BALCONY", balconySeat.getCategory());
        Assert.assertEquals("AVAILABLE", balconySeat.getStatus());
    }

    // Tests that main floor and balcony charts are independent
    @Test
    public void testMainFloorAndBalconyIndependent() {
        SeatingChart mainFloor = SeatingChart.createLoebPlayhouse();
        SeatingChart balcony = SeatingChart.createLoebPlayhouseBalcony();

        // They should have different IDs
        Assert.assertNotEquals(mainFloor.getId(), balcony.getId());

        // They should have different layout types
        Assert.assertEquals("LOEB_PLAYHOUSE", mainFloor.getLayoutType());
        Assert.assertEquals("LOEB_PLAYHOUSE_BALCONY", balcony.getLayoutType());

        // Main floor should have seat A1 (STANDARD), balcony should have AA1 (BALCONY)
        Seat mainSeat = mainFloor.findSeatById("A1");
        Seat balconySeat = balcony.findSeatById("AA1");

        Assert.assertNotNull(mainSeat);
        Assert.assertNotNull(balconySeat);
        Assert.assertEquals("STANDARD", mainSeat.getCategory());
        Assert.assertEquals("BALCONY", balconySeat.getCategory());

        // Main floor shouldn't have AA1, balcony shouldn't have A1
        Assert.assertNull(mainFloor.findSeatById("AA1"));
        Assert.assertNull(balcony.findSeatById("A1"));
    }

    // Tests PaymentRecord constructor and getters
    @Test
    public void testPaymentRecordBasics() {
        UUID paymentId = UUID.randomUUID();
        UUID reservationId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("25.00");
        Instant paidAt = Instant.now();

        PaymentRecord payment = new PaymentRecord(paymentId, reservationId, amount, "CREDIT_CARD", "PAID",
                paidAt);

        Assert.assertEquals(paymentId, payment.getId());
        Assert.assertEquals(reservationId, payment.getReservationId());
        Assert.assertEquals(amount, payment.getAmount());
        Assert.assertEquals("CREDIT_CARD", payment.getMethod());
        Assert.assertEquals("PAID", payment.getStatus());
        Assert.assertEquals(paidAt, payment.getPaidAt());
    }

    // Tests PaymentRecord setters work correctly
    @Test
    public void testPaymentRecordSetters() {
        PaymentRecord payment = new PaymentRecord();

        UUID paymentId = UUID.randomUUID();
        UUID reservationId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("50.00");
        Instant paidAt = Instant.now();

        payment.setId(paymentId);
        payment.setReservationId(reservationId);
        payment.setAmount(amount);
        payment.setMethod("DEBIT_CARD");
        payment.setStatus("REFUNDED");
        payment.setPaidAt(paidAt);

        Assert.assertEquals(paymentId, payment.getId());
        Assert.assertEquals(reservationId, payment.getReservationId());
        Assert.assertEquals(new BigDecimal("50.00"), payment.getAmount());
        Assert.assertEquals("DEBIT_CARD", payment.getMethod());
        Assert.assertEquals("REFUNDED", payment.getStatus());
        Assert.assertEquals(paidAt, payment.getPaidAt());
    }

    // Tests PaymentRecord status changes (PAID -> REFUNDED)
    @Test
    public void testPaymentRecordStatusChange() {
        UUID paymentId = UUID.randomUUID();
        UUID reservationId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("30.00");

        PaymentRecord payment = new PaymentRecord(paymentId, reservationId, amount, "CASH", "PAID", Instant.now());
        Assert.assertEquals("PAID", payment.getStatus());

        // Process refund
        payment.setStatus("REFUNDED");
        Assert.assertEquals("REFUNDED", payment.getStatus());
        Assert.assertEquals(amount, payment.getAmount()); // Amount stays the same
    }

    // Tests PricingRule constructor and getters
    @Test
    public void testPricingRuleBasics() {
        UUID ruleId = UUID.randomUUID();
        BigDecimal basePrice = new BigDecimal("10.00");

        PricingRule rule = new PricingRule(ruleId, "STANDARD", basePrice);

        Assert.assertEquals(ruleId, rule.getId());
        Assert.assertEquals("STANDARD", rule.getSeatCategory());
        Assert.assertEquals(basePrice, rule.getBasePrice());
    }

    // Tests PricingRule setters work correctly
    @Test
    public void testPricingRuleSetters() {
        PricingRule rule = new PricingRule();

        UUID ruleId = UUID.randomUUID();
        BigDecimal basePrice = new BigDecimal("15.00");

        rule.setId(ruleId);
        rule.setSeatCategory("PREMIUM");
        rule.setBasePrice(basePrice);

        Assert.assertEquals(ruleId, rule.getId());
        Assert.assertEquals("PREMIUM", rule.getSeatCategory());
        Assert.assertEquals(new BigDecimal("15.00"), rule.getBasePrice());
    }

    // Tests different pricing rules for different seat categories
    @Test
    public void testPricingRuleCategories() {
        PricingRule standardRule = new PricingRule(UUID.randomUUID(), "STANDARD", new BigDecimal("10.00"));
        PricingRule premiumRule = new PricingRule(UUID.randomUUID(), "PREMIUM", new BigDecimal("15.00"));
        PricingRule balconyRule = new PricingRule(UUID.randomUUID(), "BALCONY", new BigDecimal("8.00"));
        PricingRule accessibleRule = new PricingRule(UUID.randomUUID(), "ACCESSIBLE", new BigDecimal("10.00"));

        Assert.assertEquals("STANDARD", standardRule.getSeatCategory());
        Assert.assertEquals(new BigDecimal("10.00"), standardRule.getBasePrice());

        Assert.assertEquals("PREMIUM", premiumRule.getSeatCategory());
        Assert.assertEquals(new BigDecimal("15.00"), premiumRule.getBasePrice());

        Assert.assertEquals("BALCONY", balconyRule.getSeatCategory());
        Assert.assertEquals(new BigDecimal("8.00"), balconyRule.getBasePrice());

        Assert.assertEquals("ACCESSIBLE", accessibleRule.getSeatCategory());
        Assert.assertEquals(new BigDecimal("10.00"), accessibleRule.getBasePrice());
    }

    // Tests that database can save and load data from disk
    @Test
    public void testDatabasePersistence() throws Exception {
        String testFile = "test_persistence.dat";
        Database db1 = new Database(testFile);

        // Create and add test data
        UUID eventId = UUID.randomUUID();
        Event event = new Event(eventId, "Test Show", "Test Description", LocalDate.now(),
                LocalDate.now().plusDays(7));
        db1.upsertEvent(event);

        UUID chartId = UUID.randomUUID();
        SeatingChart chart = new SeatingChart(chartId, "TEST", 2, 2, "Test Chart");
        chart.setSeat(0, 0, new Seat("A1", "A1", "STANDARD", 0, 0, "AVAILABLE"));
        chart.setSeat(0, 1, new Seat("A2", "A2", "STANDARD", 0, 1, "AVAILABLE"));
        db1.upsertSeatingChart(chart);

        UUID timeslotId = UUID.randomUUID();
        Timeslot timeslot = new Timeslot(timeslotId, eventId, LocalDate.now(), LocalTime.NOON, 120, chartId);
        db1.upsertTimeslot(timeslot);

        // Save to disk
        db1.save();

        // Create new database instance and load from disk
        Database db2 = new Database(testFile);
        db2.load();

        // Verify data was persisted correctly
        List<Seat> availableSeats = db2.getAvailableSeats(timeslotId);
        Assert.assertEquals(2, availableSeats.size());

        // Clean up test file
        java.io.File file = new java.io.File(testFile);
        if (file.exists()) {
            file.delete();
        }
    }

    // Tests that reservations persist across save/load
    @Test
    public void testReservationPersistence() throws Exception {
        String testFile = "test_reservation_persistence.dat";
        Database db1 = new Database(testFile);

        // Set up chart and timeslot
        UUID chartId = UUID.randomUUID();
        SeatingChart chart = new SeatingChart(chartId, "GRID", 1, 2, "Test");
        chart.setSeat(0, 0, new Seat("A1", "A1", "STANDARD", 0, 0, "AVAILABLE"));
        chart.setSeat(0, 1, new Seat("A2", "A2", "PREMIUM", 0, 1, "AVAILABLE"));
        db1.upsertSeatingChart(chart);

        UUID timeslotId = UUID.randomUUID();
        Timeslot slot = new Timeslot(timeslotId, UUID.randomUUID(), LocalDate.now(), LocalTime.NOON, 120, chartId);
        db1.upsertTimeslot(slot);

        // Book seats
        UUID userId = UUID.randomUUID();
        Reservation res1 = db1.bookSeats(userId, timeslotId, Arrays.asList("A1", "A2"));
        Assert.assertNotNull(res1);
        Assert.assertEquals(new BigDecimal("25.00"), res1.getPriceTotal()); // $10 + $15

        // Save to disk
        db1.save();

        // Load into new database
        Database db2 = new Database(testFile);
        db2.load();

        // Verify only 0 seats available (both were booked)
        List<Seat> availableSeats = db2.getAvailableSeats(timeslotId);
        Assert.assertEquals(0, availableSeats.size());

        // Clean up
        java.io.File file = new java.io.File(testFile);
        if (file.exists()) {
            file.delete();
        }
    }
}
