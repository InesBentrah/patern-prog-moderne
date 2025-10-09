package fr.team92.lpm.tp1.src1;

import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ReceiverSenderTest {
    // *** Question 2
    // Mise en place des instances pour des envois de String
    private Sender<String> sSender;
    private Sender<Integer> iSender;

    private Receiver<String> sReceiver;
    private Receiver<String> sReceiverBis;
    private Receiver<Integer> iReceiver;
    private Receiver<Integer> iReceiverBis;

    @BeforeEach
    public void setUp(){
        sSender = new Sender<>();
        iSender = new Sender<>();

        sReceiver = new Receiver<>() {
            @Override
            public void accept(String message) {
                System.out.println("sReicever a reçu : " + message);
            }
        };

        iReceiver = new Receiver<>() {
             @Override
            public void accept(Integer message) {
                System.out.println("iReicever a reçu : " + message);
            }
        };

        sReceiverBis = new Receiver<>() {
            @Override
            public void accept(String message) {
                System.out.println("sReiceverBis a reçu : " + message);
            }
        };

        iReceiverBis = new Receiver<>() {
             @Override
            public void accept(Integer message) {
                System.out.println("iReiceverBis a reçu : " + message);
            }
        };
    }

    // Test pour les envois de String
    @Test
    public void testSansEcouteursString() {
        assertDoesNotThrow(() -> sSender.send("Personne n'écoute actuellement !"));
    }

    @Test
    public void testAvecEcouteurEtEnvoiString(){
        sSender.add(sReceiver);
        sSender.send("Salut !");
    }

    @Test
    public void testDeuxEcouteursEtEnvoiString(){
        sSender.add(sReceiverBis);
        sSender.send("Salut !");

    }

    @Test
    public void testSuppressionEtEnvoiString() {
        sSender.remove(sReceiverBis);
        sSender.send("sReceiver nous a quitté !");
    }

    // Test pour les envois d'Integer
    @Test
    public void testSansEcouteursInteger() {
        assertDoesNotThrow(() -> iSender.send(0));
    }

    @Test
    public void testAvecEcouteurEtEnvoiInteger(){
        iSender.add(iReceiver);
        iSender.send(1);
    }

    @Test
    public void testDeuxEcouteursEtEnvoiInteger(){
        iSender.add(iReceiverBis);
        iSender.send(2);

    }

    @Test
    public void testSuppressionEtEnvoiInteger() {
        iSender.remove(iReceiverBis);
        iSender.send(1);
    }
}
