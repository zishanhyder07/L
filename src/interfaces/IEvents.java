package interfaces;

import java.time.LocalDate;
import java.time.LocalTime;

public interface IEvents {
    List<Show> listShows(LocalDate from, LocalDate to);

    Show getShow(int showID);

    SeatingChart getSeatingChart(int showID);

    void setHoursOfOperation(LocalTime open, LocalTime close);

    void lockSection(int showId, String sectionName);






}
