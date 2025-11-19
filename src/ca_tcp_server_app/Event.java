/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ca_tcp_server_app;

/**
 *
 * @author ASUS
 */
public class Event implements Comparable<Event>{
    private final String date; 
    private final String time;
    private final String description;

    public Event(String date, String time, String description) {
        this.date = date;
        this.time = time;
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getDescription() {
        return description;
    }
    
    // This will help later on when we need to sort them by time
    @Override
    public int compareTo(Event other) {
        return this.time.compareToIgnoreCase(other.time);
    }

    @Override
    public String toString() {
        return time + ", " + description;
    }
}
