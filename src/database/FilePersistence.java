package database;

import interfaces.IFilePersistence;
import java.io.*;

/**
 * FilePersistence
 *
 * Handles saving and loading database saves to/from a file
 * 
 * @author Charles C
 *
 * @lab L21
 *
 * @date Nov 10 2025
 */

public class FilePersistence implements IFilePersistence {

	private final String dataFilePath;

	// Sets up file persistence with a specific file path
	public FilePersistence(String dataFilePath) {
		this.dataFilePath = dataFilePath;
	}

	// Grabs the file path we're using
	public String getDataFilePath() {
		return dataFilePath;
	}

	// Saves a save to file (uses a temp file for safety)
	public synchronized void save(DatabaseSave save) throws IOException {
		File file = new File(dataFilePath);
		File parent = file.getParentFile();
		if (parent != null && !parent.exists()) {
			if (!parent.mkdirs()) {
				throw new IOException("Failed to create directories for: " + parent.getAbsolutePath());
			}
		}

		File temp = new File(dataFilePath + ".tmp");
		try (ObjectOutputStream out = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(temp)))) {
			out.writeObject(save);
			out.flush();
		}
		// Replace the old file with the new one atomically
		if (!temp.renameTo(file)) {
			// Fallback: delete and rename
			if (file.exists() && !file.delete()) {
				throw new IOException("Failed to replace existing data file: " + file.getAbsolutePath());
			}
			if (!temp.renameTo(file)) {
				throw new IOException("Failed to move temp file into place: " + temp.getAbsolutePath());
			}
		}
	}

	// Loads a save from file (or returns empty if no file exists yet)
	public synchronized DatabaseSave load() throws IOException, ClassNotFoundException {
		File file = new File(dataFilePath);
		if (!file.exists()) {
			// No data yet; return empty save
			return DatabaseSave.empty();
		}
		try (ObjectInputStream in = new ObjectInputStream(new BufferedInputStream(new FileInputStream(file)))) {
			Object obj = in.readObject();
			if (!(obj instanceof DatabaseSave)) {
				throw new IOException("Unexpected data format in " + dataFilePath);
			}
			return (DatabaseSave) obj;
		}
	}
}
