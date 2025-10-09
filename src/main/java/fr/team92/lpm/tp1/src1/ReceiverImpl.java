package fr.team92.lpm.tp1.src1;

public class ReceiverImpl<T> implements Receiver<T> {

    @Override
    public void accept(T message) {
        System.out.println("Message reçu : " + message);
    }

}
