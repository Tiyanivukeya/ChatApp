/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chatapp;

import java.util.ArrayList;

/**
 *
 * @author vukey
 */

public class MessageManager {

    ArrayList<Message> sentMessages = new ArrayList<>();
    ArrayList<Message> storedMessages = new ArrayList<>();
    ArrayList<Message> disregardedMessages = new ArrayList<>();

    // 1. Add sent message
    public void addSent(String recipient, String msg, String id, String hash) {
        sentMessages.add(new Message(recipient, msg, id, hash, "Sent"));
    }

    // 2. Add stored message
    public void addStored(String recipient, String msg, String id) {
        storedMessages.add(new Message(recipient, msg, id, "", "Stored"));
    }

    // 3. Add disregarded message
    public void addDisregarded(String recipient, String msg) {
        disregardedMessages.add(new Message(recipient, msg, "", "", "Disregard"));
    }

    // 4. Display longest sent message
    public String getLongestSentMessage() {
        if (sentMessages.isEmpty()) return "No sent messages";

        Message longest = sentMessages.get(0);

        for (Message m : sentMessages) {
            if (m.message.length() > longest.message.length()) {
                longest = m;
            }
        }
        return longest.message;
    }

    // 5. Search by message ID
    public Message searchByID(String id) {
        for (Message m : sentMessages) {
            if (m.id.equals(id)) return m;
        }
        for (Message m : storedMessages) {
            if (m.id.equals(id)) return m;
        }
        return null;
    }

    // 6. Search messages by recipient
    public ArrayList<Message> searchByRecipient(String phone) {
        ArrayList<Message> results = new ArrayList<>();

        for (Message m : sentMessages)
            if (m.recipient.equals(phone)) results.add(m);

        for (Message m : storedMessages)
            if (m.recipient.equals(phone)) results.add(m);

        return results;
    }

    // 7. Delete message by hash
    public boolean deleteByHash(String hash) {
        for (Message m : sentMessages) {
            if (m.hash.equals(hash)) {
                sentMessages.remove(m);
                return true;
            }
        }
        return false;
    }

    // 8. Display full report
    public String report() {
        StringBuilder sb = new StringBuilder("*** FULL SENT MESSAGE REPORT ***\n\n");

        for (Message m : sentMessages) {
            sb.append("Recipient: ").append(m.recipient).append("\n");
            sb.append("Message ID: ").append(m.id).append("\n");
            sb.append("Hash: ").append(m.hash).append("\n");
            sb.append("Message: ").append(m.message).append("\n\n");
        }

        return sb.toString();
    }

    // ✔ Needed by your ChatApp class
    public int getSentCount() {
        return sentMessages.size();
    }
}