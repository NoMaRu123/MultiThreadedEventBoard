package ca_tcp_server_app;

// I dedicated this class for custom Exeption that will be call inside the client Handler, server.
public class InvalidCommandException extends Exception{

    //Constructor
    public InvalidCommandException(String message) {
        super(message);
    }
    
}

