/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package chatapp;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author vukey
 */
public class ChatAppTest {
    
    public ChatAppTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of main method, of class ChatApp.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        ChatApp.main(args);
        // TODO review the generated test code and remove the default call to fail.
       
    }

    /**
     * Test of run method, of class ChatApp.
     */
    @Test
    public void testRun() {
        System.out.println("run");
        ChatApp instance = new ChatApp();
        instance.run();
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of menu method, of class ChatApp.
     */
    @Test
    public void testMenu() {
        System.out.println("menu");
        ChatApp instance = new ChatApp();
        instance.menu();
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of sendMessage method, of class ChatApp.
     */
    @Test
    public void testSendMessage() {
        System.out.println("sendMessage");
        ChatApp instance = new ChatApp();
        instance.sendMessage();
        // TODO review the generated test code and remove the default call to fail.
       
    }

    /**
     * Test of createID method, of class ChatApp.
     */
    @Test
    public void testCreateID() {
        System.out.println("createID");
        ChatApp instance = new ChatApp();
        String expResult = "";
        String result = instance.createID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of searchID method, of class ChatApp.
     */
    @Test
    public void testSearchID() {
        System.out.println("searchID");
        ChatApp instance = new ChatApp();
        instance.searchID();
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of searchRecipient method, of class ChatApp.
     */
    @Test
    public void testSearchRecipient() {
        System.out.println("searchRecipient");
        ChatApp instance = new ChatApp();
        instance.searchRecipient();
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of deleteHash method, of class ChatApp.
     */
    @Test
    public void testDeleteHash() {
        System.out.println("deleteHash");
        ChatApp instance = new ChatApp();
        instance.deleteHash();
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of showLongest method, of class ChatApp.
     */
    @Test
    public void testShowLongest() {
        System.out.println("showLongest");
        ChatApp instance = new ChatApp();
        instance.showLongest();
        // TODO review the generated test code and remove the default call to fail.
        
    }

    /**
     * Test of showReport method, of class ChatApp.
     */
    @Test
    public void testShowReport() {
        System.out.println("showReport");
        ChatApp instance = new ChatApp();
        instance.showReport();
        // TODO review the generated test code and remove the default call to fail.
        
    }
    
}
