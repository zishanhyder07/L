package interfaces;

import models.*;
import java.util.List;

/**
 * Interface defining operations related to creating, viewing, and canceling reservations.
 * @author Zishan Hyder, L21
 * @version November 10, 2025
 */

public interface IReservation {

    /**
     * Books one or more seats for a show.
     */
    Reservation makeReservation(int userId, int showId, List<SeatIdentifier> seats) throws ReservationException;

    /**
     * Cancels an active reservation.
     */
    boolean cancelReservation(int reservationId, int userId) throws AuthorizationException;

    /**
     * Lists all reservations made by a specific user.
     */
    List<Reservation> listReservationsForUser(int userId);

}
