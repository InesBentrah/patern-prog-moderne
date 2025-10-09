package fr.team92.lpm.tp1.src1;

import java.util.ArrayList;
import java.util.List;

public class Sender<T> {

    private final List<Receiver<T>> subscribers = new ArrayList<>();

    public boolean add(Receiver<T> subscriber) {
        if (!subscribers.contains(subscriber)) {
            subscribers.add(subscriber);
            return true;
        }
        return false;
    }


    public boolean remove(Receiver<T> subscriber) {
        if (subscribers.contains(subscriber)) {
            subscribers.remove(subscriber);
            return true;
        }
        return false;
    }


    public void send(T message) {
        for (Receiver<T> subscriber : subscribers) {
            subscriber.accept(message);
        }
    }
}
