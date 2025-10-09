package fr.team92.lpm.tp1.src2;


import java.util.ArrayList;
import java.util.List;

import fr.team92.lpm.tp1.src1.Receiver;

public class Sender<T> {

    private final List<Receiver<? super T>> subscribers = new ArrayList<>();
    private final List<T> history = new ArrayList<>();

    public boolean add(Receiver<? super T> subscriber) {
        if (!subscribers.contains(subscriber)) {
            subscribers.add(subscriber);
            return true;
        }
        return false;
    }


    public boolean remove(Receiver<? super T> subscriber) {
        return subscribers.remove(subscriber);
    }


    public void send(T message) {
        history.add(message);
        for (Receiver<? super T> subscriber : subscribers) {
            subscriber.accept(message);
        }
    }

    public void sendAll(List<? extends T> msgs) {
        for (T msg : msgs) {
            send(msg);
        }
    }

    public void getHistory(List<? super T> msgs, int n){
        if (n < 0 || msgs == null) {
            throw new IllegalArgumentException();
        }
        if (n > history.size()) {
            msgs.addAll(history);
        } else {
            msgs.addAll(history.subList(history.size() - n, history.size()));
        }
    }

}
