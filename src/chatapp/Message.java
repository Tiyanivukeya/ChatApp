/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapp;

/**
 *
 * @author vukey
 */
public class Message {
    String recipient;
    String message;
    String id;
    String hash;
    String flag; // Sent, Stored, Disregard

    public Message(String recipient, String message, String id, String hash, String flag) {
        this.recipient = recipient;
        this.message = message;
        this.id = id;
        this.hash = hash;
        this.flag = flag;
    }
}