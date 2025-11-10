package interfaces;

import models.*;
import java.util.*;

/**
 * ISeatingChart Interface
 *
 * Defines operations for a seating chart representing a 2D grid of seats.
 * Supports seat lookup, availability queries, and chart metadata.
 *
 * @author Charles C (chin134)
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public interface ISeatingChart {

    UUID getId();

    void setId(UUID id);

    String getLayoutType();

    void setLayoutType(String layoutType);

    Seat[][] getSeats();

    void setSeats(Seat[][] seats);

    String getName();

    void setName(String name);

    int getRows();

    int getCols();

    void setSeat(int row, int col, Seat seat);

    Seat getSeat(int row, int col);

    Seat findSeatById(String seatId);

    List<Seat> getAvailableSeats();
}
