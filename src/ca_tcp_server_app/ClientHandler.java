/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca_tcp_server_app;

import java.io.*;
import java.net.Socket;
import java.util.List;
import java.util.stream.Collectors;


public class ClientHandler implements Runnable {
    private final Socket socket;
    private final List<Event> events;
    private final String clientID;

    public ClientHandler(Socket socket, List events, String clientID) {
        this.socket = socket;
        this.events = events;
        this.clientID = clientID;
    }
    
    @Override
    public void run() {
        System.out.println("clientID: " + clientID + " handler has started..");
        
        // using try with resource
        try(BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true)){
            
            String message;
            
            // Read "in"comming message from the client sending to the server.
            // Until they disconnect or ssend STOP.
            while ((message = in.readLine()) != null){
                // this will only be print to the server's console, since this client handler is reside in server.
                System.out.println("Client" + clientID + " sent: " + message);
                
                message = message.trim();
                
                if(message.equalsIgnoreCase("stop")){
                    out.println("TERMINATE");
                    break;
                }
                
                try {
                    //using handleMessage, Figures out what the action is: add, remove, or list?
                    String reply = handleMessage(message);
                    System.out.println("client " +clientID + " reply: " + reply );
                    out.println(reply);
                }catch(InvalidCommandException e) {
                    String err = "InvalidCOmmandException: " + e.getMessage();
                    System.out.println(clientID + " err: " + err);
                    out.println(err);
                }catch(Exception e){
                    String err = "Error: " + e.getMessage();
                    System.out.println(clientID + "error: " + err);
                    out.println(err);
                }
            }
   
        }catch(IOException e){
            System.out.println(clientID + " I/O Error " + e.getMessage());
        }finally {
            try {
                socket.close();
            }catch (IOException ignore){}
            System.out.println(clientID + " Disconnected.");
        }
    }
    
    
}
