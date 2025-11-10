package interfaces;

import models.*;
/**
 * Interface defining database persistence operations.
 *
 * @author Zishan Hyder, L21
 * @version November 10 2025
 */
public interface IDatabase {

    void saveUser(User user); //create User
    void saveReservation(Reservation reservation); 
    void saveShow(Show show);

    User loadUser(int userId);
    List<Reservation> loadReservationsForUser(int userId);
    List<Show> loadAllShows();

    void persistToDisk();
    void loadFromDisk();
}
