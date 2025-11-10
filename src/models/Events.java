package models;

import interfaces.IEvents;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

public class Events implements IEvents {

    private Map<Integer, Show> shows = new HashMap<>();
    private Map<Integer, SeatingChart> charts = new HashMap<>();
    private Map<Integer, Set<String>> lockedSections = new HashMap<>();
    private LocalTime openTime = LocalTime.of(9, 0);
    private LocalTime closeTime = LocalTime.of(22, 0);
    private int nextShowId = 1;

    @Override
    public List<Show> listShows(LocalDate from, LocalDate to) {
        if (from == null || to == null) {
            return new ArrayList<>();
        }

        return shows.values().stream()
                .filter(show -> !show.getDate().isBefore(from) && !show.getDate().isAfter(to))
                .collect(Collectors.toList());
    }

    @Override
    public Show getShow(int showID) {
        return shows.get(showID);
    }

    @Override
    public SeatingChart getSeatingChart(int showID) {
        return charts.get(showID);
    }

    @Override
    public void setHoursOfOperation(LocalTime open, LocalTime close) {
        if (open != null && close != null && open.isBefore(close)) {
            this.openTime = open;
            this.closeTime = close;
        }
    }

    @Override
    public void lockSection(int showId, String sectionName) {
        lockedSections.computeIfAbsent(showId, k -> new HashSet<>()).add(sectionName);
    }

    // Helper method to create shows
    public int createShow(String name, LocalDate date, LocalTime time, SeatingChart chart) {
        int id = nextShowId++;
        // Create an Event and wrap it in a Show
        Event event = new Event();
        event.setId(UUID.randomUUID());
        event.setName(name);
        event.setStartDate(date);
        event.setEndDate(date);

        Show show = new Show(event);
        shows.put(id, show);
        if (chart != null) {
            charts.put(id, chart);
        }
        return id;
    }
}