package fr.team92.lpm.tp1.src3;

import fr.team92.lpm.tp1.src1.Receiver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class FilteringSenderReceiverTest {

    private FilteringSender<String> filteringSender;
    private List<String> receivedMessages;
    private Receiver<String> receiver;
    private Filter<String> filter;
    private FilterReceiver<String> filterReceiver;

    @BeforeEach
    public void setUp() {
        filteringSender = new FilteringSender<>();
        receivedMessages = new ArrayList<>();
        receiver = message -> {
            System.out.println("\tReceiver a reçu: " + message);
            receivedMessages.add(message);
        };
        filter = message -> message.contains("test");
        filterReceiver = new FilterReceiver<>(receiver, filter);
    }

    @Test
    @Order(1)
    public void testAddFilterReceiver() {
        System.out.println("\n▶ Ajout d'un FilterReceiver");
        assertTrue(filteringSender.add(filterReceiver));
        assertFalse(filteringSender.add(filterReceiver));
    }

    @Test
    @Order(2)
    public void testAddFilterAndReceiver() {
        System.out.println("\n▶ Ajout d'un filtre et d'un récepteur séparément");
        assertTrue(filteringSender.add(filter, receiver));
        assertFalse(filteringSender.add(filter, receiver));
    }

    @Test
    @Order(3)
    public void testRemoveFilterReceiver() {
        System.out.println("\n▶ Suppression d'un FilterReceiver");
        filteringSender.add(filterReceiver);
        assertTrue(filteringSender.remove(filterReceiver));
        assertFalse(filteringSender.remove(filterReceiver));
    }

    @Test
    @Order(4)
    public void testSendWithFilter() {
        System.out.println("\n▶ Envoi avec un filtre");
        filteringSender.add(filter, receiver);

        String msg1 = "ceci est un test";
        String msg2 = "Ceci n'en ai pas un";
        filteringSender.send(msg1);
        filteringSender.send(msg2);

        assertEquals(1, receivedMessages.size());
        assertEquals(msg1, receivedMessages.get(0));
    }
}