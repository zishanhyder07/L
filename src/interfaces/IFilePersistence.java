package interfaces;

import database.DatabaseSave;
import java.io.IOException;

//Interface for file-based persistence operations
public interface IFilePersistence {

    //Returns the file path being used for persistence
    String getDataFilePath();

    //Saves a database save-file bundle to disk
    void save(DatabaseSave snapshot) throws IOException;

    //Loads a database save-file bundle from disk
    DatabaseSave load() throws IOException, ClassNotFoundException;
}
