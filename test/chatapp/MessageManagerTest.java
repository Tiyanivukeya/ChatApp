/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package chatapp;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

/**
 *
 * @author vukey
 */


public class MessageManagerTest {

    @Test
    public void testAddSentMessages() {
        MessageManager manager = new MessageManager();

        manager.addSent("0838884567", "Did you get the cake?", "ID001", "12:1");
        manager.addSent("0838884567", "It is dinner time!", "ID002", "12:2");

        assertEquals(2, manager.getSentCount());
        assertEquals("Did you get the cake?", manager.sentMessages.get(0).message);
        assertEquals("It is dinner time!", manager.sentMessages.get(1).message);
    }

    @Test
    public void testLongestMessage() {
        MessageManager manager = new MessageManager();

        manager.addSent("0838884567", "Where are you? You are late! I have asked you to be on time.", "ID003", "12:3");
        manager.addSent("0838884567", "Ok, I am leaving without you.", "ID004", "12:4");

        assertEquals(
            "Where are you? You are late! I have asked you to be on time.",
            manager.getLongestSentMessage()
        );
    }

    @Test
    public void testSearchByID() {
        MessageManager manager = new MessageManager();

        manager.addSent("0838884567", "Where are you?", "ID100", "1:1");

        Message result = manager.searchByID("ID100");

        assertNotNull(result);
        assertEquals("Where are you?", result.message);
        assertEquals("0838884567", result.recipient);
    }

    @Test
    public void testSearchByRecipient() {
        MessageManager manager = new MessageManager();

        manager.addSent("0838884567", "Where are you? You are late! I have asked you to be on time.", "ID006", "1:2");
        manager.addStored("0838884567", "Ok, I am leaving without you.", "ID007");

        ArrayList<Message> result = manager.searchByRecipient("0838884567");

        assertEquals(2, result.size());
    }

    @Test
    public void testDeleteByHash() {
        MessageManager manager = new MessageManager();

        manager.addSent("0838884567",
                "Where are you? You are late! I have asked you to be on time.",
                "ID010",
                "88:1");

        boolean deleted = manager.deleteByHash("88:1");

        assertTrue(deleted);
        assertEquals(0, manager.getSentCount());
    }

    @Test
    public void testReport() {
        MessageManager manager = new MessageManager();

        manager.addSent("0838884567", "It is dinner time!", "ID020", "77:1");

        String report = manager.report();

        assertTrue(report.contains("It is dinner time!"));
        assertTrue(report.contains("83"));
        assertTrue(report.contains("77:1"));
    }
}