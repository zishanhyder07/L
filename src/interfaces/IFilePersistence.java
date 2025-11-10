
package interfaces;

import database.DatabaseSave;
import java.io.IOException;

/**
 * IFilePersistence Interface
 *
 * Handles file-based persistence for saving and loading database state to disk.
 * Abstracts file I/O operations for the database system.
 *
 * @author Charles C
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public interface IFilePersistence {

    // Returns the file path being used for persistence
    String getDataFilePath();

    // Saves a database save-file bundle to disk
    void save(DatabaseSave snapshot) throws IOException;

    // Loads a database save-file bundle from disk
    DatabaseSave load() throws IOException, ClassNotFoundException;
}
