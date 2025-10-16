package fr.team92.lpm.tp1.src2;

import fr.team92.lpm.tp1.src2.Sender;
import fr.team92.lpm.tp1.src1.Receiver;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ReceiverSenderTest {
    private Sender<Integer> iSender;
    private Sender<Number> nSender;
    
    private Receiver<Number> nReceiver;
    private Receiver<Number> nReceiverBis;

    private List<Number> historiqueMessageRecunReceiver;
    private List<Number> historiqueMessageRecunReceiverBis;

    @BeforeAll
    public void setUp(){
        iSender = new Sender<>();
        nSender = new Sender<>();

        historiqueMessageRecunReceiver = new ArrayList<>();
        historiqueMessageRecunReceiverBis = new ArrayList<>();

        nReceiver = new Receiver<>() {
            @Override
            public void accept(Number message) {
                System.out.println("\tnReicever a reçu : " + message);
                historiqueMessageRecunReceiver.add(message);
                
            }
        };

        nReceiverBis = new Receiver<>() {
            @Override
            public void accept(Number message) {
                System.out.println("\tnReiceverBis a reçu : " + message);
                historiqueMessageRecunReceiverBis.add(message);
            }
        };
    }

    @Test
    @Order(1)
    public void testSansEcouteur() {
        System.out.println("\n▶ Distribution d'un Integer avec un Sender vide : ");

        assertDoesNotThrow(() -> iSender.send(0));
    }

    @Test
    @Order(2)
    public void testAvecEcouteurEtEnvoi() {
        System.out.println("\n▶ Ajout d'un récepteur et distribution d'un Integer : ");
        iSender.add(nReceiver);
        Integer msg = 1;
        iSender.send(msg);

        assertEquals(msg, historiqueMessageRecunReceiver.get(historiqueMessageRecunReceiver.size() - 1));
    }

    @Test
    @Order(3)
    public void testDeuxEcouteursEtEnvoi() {
        System.out.println("\n▶ Ajout d'un autre récepteur et distribution d'un Integer : ");
        iSender.add(nReceiverBis);
        Integer msg = 2;
        iSender.send(msg);

        assertEquals(msg, historiqueMessageRecunReceiver.get(historiqueMessageRecunReceiver.size() - 1));
        assertEquals(msg, historiqueMessageRecunReceiverBis.get(historiqueMessageRecunReceiverBis.size() - 1));
    }
    @Test
    @Order(4)
    public void testEnvoiIntegerGroupe(){
        System.out.println("\n▶ Distribution d'une liste d'Integer : ");
        List<Integer> listMsg = new ArrayList<>();
        listMsg.add(3);
        listMsg.add(4);
        iSender.sendAll(listMsg);

        assertEquals(3, historiqueMessageRecunReceiver.get(historiqueMessageRecunReceiver.size() - 2));
        assertEquals(4, historiqueMessageRecunReceiver.get(historiqueMessageRecunReceiver.size() - 1));
        assertEquals(3, historiqueMessageRecunReceiverBis.get(historiqueMessageRecunReceiverBis.size() - 2));
        assertEquals(4, historiqueMessageRecunReceiverBis.get(historiqueMessageRecunReceiverBis.size() - 1));
    }

    @Test
    @Order(5)
    public void testEnvoiDoubleGroupe(){
        System.out.println("\n▶ Distribution d'une liste de Double : ");
        List<Double> listMsg = Arrays.asList(3.14, 2.09);
        nSender.add(nReceiver);
        nSender.add(nReceiverBis);
        nSender.sendAll(listMsg);

        assertEquals(3.14, historiqueMessageRecunReceiver.get(historiqueMessageRecunReceiver.size() - 2).doubleValue() , 0.0001);
        assertEquals(2.09, historiqueMessageRecunReceiver.get(historiqueMessageRecunReceiver.size() - 1).doubleValue() , 0.0001);
        assertEquals(3.14, historiqueMessageRecunReceiverBis.get(historiqueMessageRecunReceiverBis.size() - 2).doubleValue() , 0.0001);
        assertEquals(2.09, historiqueMessageRecunReceiverBis.get(historiqueMessageRecunReceiverBis.size() - 1).doubleValue() , 0.0001);
    }

    @Test
    @Order(6)
    public void testSuppressionEtEnvoi() {
        System.out.println("\n▶ Suppression d'un recepteur et distribution d'un Integer : ");
        
        iSender.remove(nReceiver);
        Integer msg = 5;
        iSender.send(msg);

        assertNotEquals(msg, historiqueMessageRecunReceiver.get(historiqueMessageRecunReceiver.size() - 1));
        assertEquals(msg, historiqueMessageRecunReceiverBis.get(historiqueMessageRecunReceiverBis.size() - 1));
    }

    @Test
    @Order(7)
    public void testHistorique() {
        System.out.println("\n▶ Vérification de l'historique du Sender : ");

        iSender.send(6);
        iSender.send(7);
        List<Number> historique = new ArrayList<>();
        iSender.getHistory(historique, 2);
        assertEquals(historique.get(0), historiqueMessageRecunReceiverBis.get(historiqueMessageRecunReceiverBis.size() - 2));
        assertEquals(historique.get(1), historiqueMessageRecunReceiverBis.get(historiqueMessageRecunReceiverBis.size() - 1));
    }

    @Test
    @Order(8)
    public void testGetHistoriqueAvecArgumentInvalide() {
        System.out.println("\n▶ Test de getHistory avec des arguments invalides");
        assertThrows(IllegalArgumentException.class, () -> iSender.getHistory(null, 1));
        assertThrows(IllegalArgumentException.class, () -> iSender.getHistory(new ArrayList<>(), -1));
    }
}
