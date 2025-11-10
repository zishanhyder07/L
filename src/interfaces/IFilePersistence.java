package interfaces;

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
    String getFilePath();

    // Saves the persistence object to disk
    void save() throws IOException;
}