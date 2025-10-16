package fr.team92.lpm.tp1.src1;

import fr.team92.lpm.tp1.src1.Sender;
import fr.team92.lpm.tp1.src1.Receiver;
import fr.team92.lpm.tp1.src1.ReceiverImpl;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ReceiverSenderTest {
    // Mise en place des instances pour des envois de String
    private Sender<String> sSender;
    private Sender<Integer> iSender;

    private Receiver<String> sReceiver;
    private Receiver<String> sReceiverBis;
    private Receiver<Integer> iReceiver;
    private Receiver<Integer> iReceiverBis;

    private String dernierMessageRecusReceiver;
    private String dernierMessageRecusReceiverBis;
    private Integer dernierMessageRecuiReceiver;
    private Integer dernierMessageRecuiReceiverBis;

    @BeforeAll
    public void setUp(){
        sSender = new Sender<>();
        iSender = new Sender<>();

        dernierMessageRecusReceiver = null;
        dernierMessageRecusReceiverBis = null;
        dernierMessageRecuiReceiver = null;
        dernierMessageRecuiReceiverBis = null;

        sReceiver = new Receiver<>() {
            @Override
            public void accept(String message) {
                System.err.println("\tsReicever a reçu : " + message);
                dernierMessageRecusReceiver = message;
            }
        };

        iReceiver = new Receiver<>() {
             @Override
            public void accept(Integer message) {
                System.err.println("\tiReicever a reçu : " + message);
                dernierMessageRecuiReceiver = message;
            }
        };

        sReceiverBis = new Receiver<>() {
            @Override
            public void accept(String message) {
                System.err.println("\tsReiceverBis a reçu : " + message);
                dernierMessageRecusReceiverBis = message;
            }
        };

        iReceiverBis = new Receiver<>() {
             @Override
            public void accept(Integer message) {
                System.err.println("\tiReiceverBis a reçu : " + message);
                dernierMessageRecuiReceiverBis = message;
            }
        };
    }

    // Test pour les envois de String
    @Test
    @Order(1)
    public void testSansEcouteursString() {
        System.out.println("\n▶ Distribution d'un message avec un Sender vide : ");
        
        assertDoesNotThrow(() -> sSender.send("Personne n'écoute actuellement !"));
    }

    @Test
    @Order(2)
    public void testAvecEcouteurEtEnvoiString(){
        System.out.println("\n▶ Ajout d'un récepteur et distribution d'un message : ");
        sSender.add(sReceiver);
        String msg = "Bienvenue à sReceiver !";
        sSender.send(msg);

        assertEquals(msg, dernierMessageRecusReceiver);
    }

    @Test
    @Order(3)
    public void testDeuxEcouteursEtEnvoiString(){
        System.out.println("\n▶ Ajout d'un autre récepteur et distribution d'un message : ");
        sSender.add(sReceiverBis);
        String msg = "Bienvenue à sReceiverBis !";
        sSender.send(msg);

        assertEquals(msg, dernierMessageRecusReceiver);
        assertEquals(msg, dernierMessageRecusReceiverBis);
    }

    @Test
    @Order(4)
    public void testSuppressionEtEnvoiString() {
        System.out.println("\n▶ Suppression d'un recepteur et distribution d'un message : ");
        
        sSender.remove(sReceiver);
        String msg = "sReceiver nous a quitté !";
        sSender.send(msg);

        assertNotEquals(msg, dernierMessageRecusReceiver);
        assertEquals(msg, dernierMessageRecusReceiverBis);
    }

    @Test
    @Order(5)
    public void testSuppressionInexistantString() {
        System.out.println("\n▶ Suppression d'un récepteur inexistant : ");
        assertFalse(sSender.remove(new ReceiverImpl<>()));
    }

    // Test pour les envois d'Integer
    @Test
    @Order(6)
    public void testSansEcouteursInteger() {
        System.out.println("\n▶ Distribution d'un integer avec un Sender vide : ");

        assertDoesNotThrow(() -> iSender.send(0));
    }

    @Test
    @Order(7)
    public void testAvecEcouteurEtEnvoiInteger(){
        System.out.println("\n▶ Ajout d'un recepteur et distribution d'un integer : ");
        iSender.add(iReceiver);
        Integer msg = 1;
        iSender.send(msg);

        assertEquals(msg, dernierMessageRecuiReceiver);
    }

    @Test
    @Order(8)
    public void testDeuxEcouteursEtEnvoiInteger(){
        System.out.println("\n▶ Ajout d'un autre recepteur et distribution d'un integer : ");
        iSender.add(iReceiverBis);
        Integer msg = 2;
        iSender.send(msg);

        assertEquals(msg, dernierMessageRecuiReceiver);        
        assertEquals(msg, dernierMessageRecuiReceiverBis);
    }

    @Test
    @Order(9)
    public void testSuppressionEtEnvoiInteger() {
        System.out.println("\n▶ Suppression d'un recepteur et distribution d'un integer : ");
        
        iSender.remove(iReceiver);
        Integer msg = 1;
        iSender.send(msg);

        assertNotEquals(msg, dernierMessageRecuiReceiver);
        assertEquals(msg, dernierMessageRecuiReceiverBis);
    }

    @Test
    @Order(10)
    public void testSuppressionInexistantInteger() {
        System.out.println("\n▶ Suppression d'un récepteur inexistant : ");
        assertFalse(iSender.remove(new ReceiverImpl<>()));
    }
}
