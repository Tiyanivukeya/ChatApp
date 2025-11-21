/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chatapp;

import javax.swing.JOptionPane;
import javax.swing.*;
import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author vukey
 */
public class ChatApp {

    String registeredUser;
    String registeredPassword;
    String registeredPhone;

    ArrayList<String> recipientPhone = new ArrayList<>();
    ArrayList<String> hashID = new ArrayList<>();
    ArrayList<String> uniqueMessageID = new ArrayList<>();

    Random random = new Random();
    static validate user = new validate();

    MessageManager manager = new MessageManager();

    public static void main(String[] args) {
        ChatApp app = new ChatApp();
        app.run();
    }

    public void run() {

        String firstName = JOptionPane.showInputDialog("Enter Your first name");
        String lastName = JOptionPane.showInputDialog("Enter Your last name");

        String username = JOptionPane.showInputDialog("Enter Your username");
        

        if (user.userName(username)) {
            JOptionPane.showMessageDialog(null, "UserName successfully captured");
        } else {
            JOptionPane.showMessageDialog(null, "Invalid username");
            return;
        }

        String password = JOptionPane.showInputDialog("Enter your password");

        if (user.password(password)) {
            JOptionPane.showMessageDialog(null, "Password successfully captured");
        } else {
            JOptionPane.showMessageDialog(null, "Invalid password");
            return;
        }

        String cellNumber = JOptionPane.showInputDialog("Enter Your cellphone number");

        if (!user.cellPhone(cellNumber)) {
            JOptionPane.showMessageDialog(null, "Invalid cellphone number");
            return;
        }

        user.SaveInfo(username, password, firstName + " " + lastName);

        registeredUser = username;
        registeredPassword = password;
        registeredPhone = cellNumber;

        JOptionPane.showMessageDialog(null, "Registration complete. Login");

        String loginUser = JOptionPane.showInputDialog("Enter your Username");
        String loginPassword = JOptionPane.showInputDialog("Enter Your Password");

        if (loginUser.equals(registeredUser) && loginPassword.equals(registeredPassword)) {
            JOptionPane.showMessageDialog(null, "Welcome!");
            menu();
        } else {
            JOptionPane.showMessageDialog(null, "Incorrect login");
        }
    }

    // ------------------------------------------------------------------------
    // MENU
    // ------------------------------------------------------------------------
    public void menu() {

        String[] opts = {
                "Send Message",
                "Search by Message ID",
                "Search by Recipient",
                "Delete by Hash",
                "Longest Message",
                "Display Report",
                "Exit"
        };

        while (true) {
            int choice = JOptionPane.showOptionDialog(null, "Choose an option",
                    "MENU", 0, 1, null, opts, opts[0]);

            switch (choice) {
                case 0 -> sendMessage();
                case 1 -> searchID();
                case 2 -> searchRecipient();
                case 3 -> deleteHash();
                case 4 -> showLongest();
                case 5 -> showReport();
                case 6 -> System.exit(0);
            }
        }
    }

    // ------------------------------------------------------------------------
    // SEND MESSAGE
    // ------------------------------------------------------------------------

    public void sendMessage() {

        String recipient = JOptionPane.showInputDialog("Enter recipient number");

        if (!user.cellPhone(recipient)) {
            JOptionPane.showMessageDialog(null, "Invalid number");
            return;
        }

        String message = JOptionPane.showInputDialog("Enter your message:");

        String[] options = {"Send", "Store", "Disregard"};
        int action = JOptionPane.showOptionDialog(null, "Action", "Message",
                0, 1, null, options, options[0]);

        String id = createID();
        String hash = id.substring(0, 2) + ":" + (manager.getSentCount() + 1);

        if (action == 0) {
            manager.addSent(recipient, message, id, hash);
            JOptionPane.showMessageDialog(null, "Sent.\nID: " + id + "\nHash: " + hash);
        } else if (action == 1) {
            manager.addStored(recipient, message, id);
            JOptionPane.showMessageDialog(null, "Stored.");
        } else {
            manager.addDisregarded(recipient, message);
            JOptionPane.showMessageDialog(null, "Disregarded.");
        }
    }

    public String createID() {
        String id;
        do {
            id = "" + (1 + random.nextInt(9)) + String.format("%09d", random.nextInt(1_000_000_000));
        } while (uniqueMessageID.contains(id));

        uniqueMessageID.add(id);
        return id;
    }

    // ------------------------------------------------------------------------
    // SEARCH BY ID
    // ------------------------------------------------------------------------

    public void searchID() {
        String id = JOptionPane.showInputDialog("Enter message ID:");

        Message result = manager.searchByID(id);

        if (result == null) {
            JOptionPane.showMessageDialog(null, "No message found");
        } else {
            JOptionPane.showMessageDialog(null,
                    "Recipient: " + result.recipient +
                    "\nMessage: " + result.message);
        }
    }

    // ------------------------------------------------------------------------
    // SEARCH BY RECIPIENT
    // ------------------------------------------------------------------------

    public void searchRecipient() {
        String phone = JOptionPane.showInputDialog("Enter recipient number:");

        ArrayList<Message> list = manager.searchByRecipient(phone);

        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No messages found");
            return;
        }

        StringBuilder sb = new StringBuilder("Messages:\n\n");
        for (Message m : list) sb.append(m.message).append("\n\n");

        JOptionPane.showMessageDialog(null, sb.toString());
    }

    // ------------------------------------------------------------------------
    // DELETE BY HASH
    // ------------------------------------------------------------------------

    public void deleteHash() {
        String hash = JOptionPane.showInputDialog("Enter message hash:");

        if (manager.deleteByHash(hash)) {
            JOptionPane.showMessageDialog(null, "Message deleted");
        } else {
            JOptionPane.showMessageDialog(null, "Hash not found");
        }
    }

    // ------------------------------------------------------------------------
    // LONGEST SENT MESSAGE
    // ------------------------------------------------------------------------

    public void showLongest() {
        JOptionPane.showMessageDialog(null,
                "Longest message:\n" + manager.getLongestSentMessage());
    }

    // ------------------------------------------------------------------------
    // FULL REPORT
    // ------------------------------------------------------------------------

    public void showReport() {
        JOptionPane.showMessageDialog(null, manager.report());
    }
}