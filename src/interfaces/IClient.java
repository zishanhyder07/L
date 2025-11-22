package interfaces;

/**
 * Basic client interface for connecting to a server
 * and sending/receiving text messages.
 * @author Sneha Manjunath (manjun12)
 * @version 2025-11-22
 */
public interface IClient {

    /** Connect to the server at the given host and port. */
    void connect(String host, int port) throws Exception;

    /** Send a text message to the server. */
    void send(String message) throws Exception;

    /** Receive one line of text from the server. */
    String receive() throws Exception;

    /** Close the connection. */
    void close() throws Exception;
}
