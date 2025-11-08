package interfaces;

import models.*;
import java.util.*;

//Interface for database save operations
public interface IDatabaseSave {
    
    //Returns the events list
    List<Event> getEvents();
    
    //Returns the timeslots list
    List<Timeslot> getTimeslots();
    
    //Returns the seating charts list
    List<SeatingChart> getCharts();
    
    //Returns the reservations list
    List<Reservation> getReservations();
    
    //Creates an empty save
    static IDatabaseSave empty() {
        return null; //Implementation will provide this
    }
}
