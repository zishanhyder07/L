package interfaces;
/**
 * Basic server interface which will allow the client to connect 
 * and send messages via strings.
 * @author Srishti Shenoy (shenoy21)
 * @version 2025-11-22
 */
public interface IServer extends Runnable {

    /** Start the server and begin accepting clients. */
    void start(int port) throws Exception;

    /** Stop the server and close all connections. */
    void stop() throws Exception;
}
