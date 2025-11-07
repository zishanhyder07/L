package interfaces;

import java.util.List;

public interface IReservation {

    Reservation makeReservation(int userId, int showId, List<SeatIdentifier> seats throws ReservationException);

    boolean cancelReservation(int reservationId, int userId) throws AuthorizationException;

    List<Reservation> listReservationsForUser(int userId);

}
