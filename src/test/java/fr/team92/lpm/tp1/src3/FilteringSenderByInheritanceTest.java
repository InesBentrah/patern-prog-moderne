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
class FilteringSenderByInheritanceTest {

    private FilteringSenderByInheritance<String> filteringSender;
    private List<String> receivedMessages;
    private Receiver<String> receiver;
    private List<String> receivedMessagesBis;
    private Receiver<String> receiverBis;


    @BeforeEach
    public void setUp() {
        filteringSender = new FilteringSenderByInheritance<>();
        receivedMessages = new ArrayList<>();
        receiver = message -> {
            System.out.println("\tReceiver a reçu: " + message);
            receivedMessages.add(message);
        };
        receivedMessagesBis = new ArrayList<>();
        receiverBis = message -> {
            System.out.println("\tReceiverBis a reçu: " + message);
            receivedMessagesBis.add(message);
        };
    }

    @Test
    @Order(1)
    public void testAddReceiverWithFilter() {
        System.out.println("\n▶ Ajout d'un récepteur avec un filtre");
        Filter<String> filter = message -> message.contains("test");
        assertTrue(filteringSender.add(receiver, filter));
    }

    @Test
    @Order(2)
    public void testSendToFilteredReceiver() {
        System.out.println("\n▶ Envoi à un récepteur filtré");
        Filter<String> filter = message -> message.length() > 5;
        filteringSender.add(receiver, filter);

        String msg1 = "court";
        String msg2 = "long message";
        filteringSender.send(msg1);
        filteringSender.send(msg2);
        assertEquals(1, receivedMessages.size());
        assertEquals(msg2, receivedMessages.get(0));
    }

    @Test
    @Order(3)
    public void testSendToMultipleFilteredReceivers() {
        System.out.println("\n▶ Envoi à plusieurs récepteurs filtrés");
        Filter<String> filter1 = message -> message.startsWith("a");
        Filter<String> filter2 = message -> message.endsWith("z");

        filteringSender.add(receiver, filter1);
        filteringSender.add(receiverBis, filter2);
        String msg1 = "arbre";
        String msg2 = "quartz";
        String msg3 = "banane";


        filteringSender.send(msg1);
        filteringSender.send(msg2);
        filteringSender.send(msg3);

        assertEquals(1, receivedMessages.size());
        assertEquals(msg1, receivedMessages.get(0));
        assertEquals(1, receivedMessagesBis.size());
        assertEquals(msg2, receivedMessagesBis.get(0));
    }

    @Test
    @Order(4)
    public void testNoSendWhenFilterIsFalse() {
        System.out.println("\n▶ Aucun envoi quand le filtre est faux");
        filteringSender.add(receiver, DefaultFilters.ALWAYS_FALSE);
        filteringSender.send("n'importe quel message");
        assertTrue(receivedMessages.isEmpty());
    }

    @Test
    @Order(5)
    public void testSendWhenFilterIsTrue() {
        System.out.println("\n▶ Envoi quand le filtre est vrai");
        filteringSender.add(receiver, DefaultFilters.ALWAYS_TRUE);

        String msg = "n'importe quel message";
        filteringSender.send(msg);
        assertEquals(1, receivedMessages.size());
        assertEquals(msg, receivedMessages.get(0));
    }
}