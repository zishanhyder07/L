package interfaces;
/**
 * IClientHandler
 *
 * Basic interface for the class ClientHandler, which 
 * handles each individual client connection, and processes
 * commands that are imputed.
 *
 * @author Srishti Shenoy (shenoy21)
 *
 * @version 2025-11-23
 */
public interface IClientHandler extends Runnable {
  
  String handleCommand(String msg); //parses and executes imputed command from client. 
}
