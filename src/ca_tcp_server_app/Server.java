
package ca_tcp_server_app;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Server {

    private static ServerSocket servSock;
    private static final int PORT = 1234;
    private static int clientCounter = 0;
    
    // Create shared memory between client, this events will be passed to every new clientHandler created
    private static final List<Event> events = Collections.synchronizedList(new ArrayList<>());
    
    // Create port and run a loop that will run the method that will create handler object for each thread
    public static void main(String[] args) {
        System.out.println("Starting the port...");
        try {
            servSock = new ServerSocket(PORT);
            System.out.println("Server is listening on port: " + PORT);
        
        }catch(IOException e){
            System.out.println("Unable to Connect to the port.");
            e.printStackTrace();
            System.exit(1);
        }
        
        // accept new client forever...
        do {
            runOnce();
        } while (true);    
    }
    
    private static void runOnce() {
        Socket link = null;
        try {
            link = servSock.accept();
            clientCounter++;
            
            String clientID = "client: " + clientCounter;
            
            // create a handler for this client
            Runnable handler = new ClientHandler(link, events, clientID);
            Thread t = new Thread(handler);
            t.start();
        }catch(IOException e1){
            e1.printStackTrace();
            try {
                System.out.println("\n* Closing the socket connection... ");
                if (link != null){
                    link.close();
                }
            }catch(IOException e2){
                System.out.println("Unable to connect!");
                System.exit(1);
            }
        }
    }
    
}
