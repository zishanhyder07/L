
package database;

import interfaces.IFilePersistence;
import java.io.*;
import java.util.*;
import models.*;

/**
 * FilePersistence
 *
 * Implements solutions to abstract methods described in IDatabaseSave
 * interface and IFilePersistence interface, including getter methods for events,
 * seating, and reservations, and allows saved Database to be stored on the disk
 * in a retrievable text-file, in order to allow data to persist through reboots.
 *
 * @author Srishti Shenoy (shenoy21), L21
 *
 * @version 10th November, 2025.
 */

public class FilePersistence implements IFilePersistence, Serializable {

    public ArrayList<Event> events = new ArrayList<>();
    public ArrayList<Timeslot> timeslots = new ArrayList<>();
    public ArrayList<SeatingChart> charts = new ArrayList<>();
    public ArrayList<Reservation> reservations = new ArrayList<>();
    private final String filePath;

    //getter/accessor method for Events
    public List<Event> getEvents() {
        return events;
    }

    //getter/accessor method for Timeslots
    public List<Timeslot> getTimeslots() {
        return timeslots;
    }

    //getter/accessor method for the Seating chart of Loeb Playhouse.
    public List<SeatingChart> getCharts() {
        return charts;
    }

    //getter/accessor method for Reservations made
    public List<Reservation> getReservations() {
        return reservations;
    }

    //creates an empty file/instance
    public static FilePersistence empty() {
        return new FilePersistence("database.dat");
    }

    //creates an empty file/instance with specified path
    public static FilePersistence empty(String filePath) {
        return new FilePersistence(filePath);
    }

    //constructor that initializises filepath
    public FilePersistence(String filePath) {
        this.filePath = filePath;
    }

    // Returns the file path (accessor)
    public String getFilePath() {
        return filePath;
    }

    // Save this object to file, thread safe, synchronized method
    public synchronized void save() throws IOException {
        File file = new File(filePath);
        File parent = file.getParentFile();

        if (parent != null && !parent.exists()) {
            if (!parent.mkdirs()) {
                throw new IOException("Directory could not be created for: " + parent.getAbsolutePath());
            }
        }

        File temp = new File(filePath + ".tmp");
        try (ObjectOutputStream out = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(temp)))) {
            out.writeObject(this);
            out.flush();
        }

        // Replace old file with new one, thread safe (done atomically)
        if (!temp.renameTo(file)) {
            if (file.exists() && !file.delete()) {
                throw new IOException("Could not replace existing file: " + file.getAbsolutePath());
            }
            if (!temp.renameTo(file)) {
                throw new IOException("Could not move the file to new location: " + temp.getAbsolutePath());
            }
        }
    }

    // Loads data from file, or returns empty if no file exists
    public static synchronized FilePersistence load(String filePath) throws IOException, ClassNotFoundException {
        File file = new File(filePath);
        if (!file.exists()) {
            return FilePersistence.empty(filePath);
        }

        try (ObjectInputStream in = new ObjectInputStream(new BufferedInputStream(new FileInputStream(file)))) {
            Object obj = in.readObject();
            if (!(obj instanceof FilePersistence)) {
                throw new IOException("Unexpected data format in " + filePath);
            }
            return (FilePersistence) obj;
        }
    }

} //end class
