package fr.team92.lpm.tp1.src1;

import fr.team92.lpm.tp1.src1.Sender;
import fr.team92.lpm.tp1.src1.Receiver;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.TestMethodOrder;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public abstract class ReceiverSenderGeneriqueTest<T> {
    private Sender<T> sender;
    private Receiver<T> receiver;
    private Receiver<T> receiverBis;

    private T dernierMessageRecuReceiver;
    private T dernierMessageRecuReceiverBis;

    protected abstract T messageBienvenu();
    protected abstract T messageSimple();
    protected abstract T messageAdieu();

    @BeforeAll
    public void setUp(){
        sender = new Sender<>();
        dernierMessageRecuReceiver = null;
        dernierMessageRecuReceiverBis = null;

        receiver = new Receiver<>() {
            @Override
            public void accept(T message){
                System.out.println("\treceiver a reçu :" + message);
                dernierMessageRecuReceiver = message;
            }
        };

        receiverBis = new Receiver<>() {
            @Override
            public void accept(T message){
                System.out.println("\treceiverBis a reçu :" + message);
                dernierMessageRecuReceiverBis = message;
            }
        };
    }

    @Test
    @Order(1)
    public void testSansEcouteursString() {
        System.out.println("\n▶ Distribution d'un événement avec un Sender vide : ");
        
        assertDoesNotThrow(() -> sender.send(messageSimple()));
    }

    @Test
    @Order(2)
    public void testAvecEcouteurEtEnvoi(){
        System.out.println("\n▶ Ajout d'un récepteur et distribution d'un événement");
        sender.add(receiver);
        sender.send(messageBienvenu());

        assertEquals(messageBienvenu(), dernierMessageRecuReceiver);
    }

    @Test
    @Order(3)
    public void testDeuxEcouteursEtEnvoi(){
        System.out.println("\n▶ Ajout d'un autre récepteur et distribution d'un événement");
        sender.add(receiverBis);
        sender.send(messageBienvenu());

        assertEquals(messageBienvenu(), dernierMessageRecuReceiver);
        assertEquals(messageBienvenu(), dernierMessageRecuReceiverBis);
    }

    @Test
    @Order(4)
    public void testSuppressionEtEnvoi() {
        System.out.println("\n▶ Suppression d'un récepteur et distribution d'un événement");
        
        sender.remove(receiver);
        sender.send(messageAdieu());

        assertNotEquals(messageAdieu(), dernierMessageRecuReceiver);  
        assertEquals(messageAdieu(), dernierMessageRecuReceiverBis);
    }

    @Test
    @Order(5)
    public void testSuppressionInexistant() {
        System.out.println("\n▶ Suppression d'un récepteur inexistant : ");
        assertFalse(sender.remove(new ReceiverImpl<>()));
    }
}
