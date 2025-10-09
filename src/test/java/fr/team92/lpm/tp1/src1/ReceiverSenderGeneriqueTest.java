package fr.team92.lpm.tp1.src1;

import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public abstract class ReceiverSenderGeneriqueTest<T> {
    private Sender<T> sender;
    private Receiver<T> receiver;
    private Receiver<T> receiverBis;

    protected abstract T messageBienvenu();
    protected abstract T messageSimple();
    protected abstract T messageAdieu();

    @BeforeEach
    public void setUp(){
        sender = new Sender<>();

        receiver = new Receiver<>() {
            @Override
            public void accept(T message){
                System.out.println("receiver a reçu :" + message.toString());
            }
        };

        receiverBis = new Receiver<>() {
            @Override
            public void accept(T message){
                System.out.println("receiverBis a reçu :" + message.toString());
            }
        };
    }

    @Test
    public void testSansEcouteursString() {
        assertDoesNotThrow(() -> sender.send(messageSimple()));
    }

    @Test
    public void testAvecEcouteurEtEnvoi(){
        sender.add(receiver);
        sender.send(messageBienvenu());
    }

    @Test
    public void testDeuxEcouteursEtEnvoi(){
        sender.add(receiverBis);
        sender.send(messageBienvenu());
    }

    @Test
    public void testSuppressionEtEnvoi() {
        sender.remove(receiverBis);
        sender.send(messageAdieu());
    }
}
