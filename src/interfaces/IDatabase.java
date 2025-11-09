package interfaces;
/**
 * Interface defining database persistence operations.
 */
public interface IDatabase {

    void saveUser(User user);
    void saveReservation(Reservation reservation);
    void saveShow(Show show);

    User loadUser(int userId);
    List<Reservation> loadReservationsForUser(int userId);
    List<Show> loadAllShows();

    void persistToDisk();
    void loadFromDisk();
}
