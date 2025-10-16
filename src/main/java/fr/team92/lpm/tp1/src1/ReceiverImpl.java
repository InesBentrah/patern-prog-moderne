package fr.team92.lpm.tp1.src1;

/**
 * Implémentation basique de Receiver qui affiche le message reçu.
 */
public class ReceiverImpl<T> implements Receiver<T> {

    @Override
    public void accept(T message) {
        System.out.println("Message reçu : " + message);
    }

}
