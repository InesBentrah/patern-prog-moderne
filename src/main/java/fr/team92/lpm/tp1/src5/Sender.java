package fr.team92.lpm.tp1.src5;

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

    public <S> void add(Sender<S> d, Converter<T,S> f) {
        if (d == null || f == null) {
            throw new IllegalArgumentException("Les arguments ne doivent pas être nuls");
        }

        Receiver<T> r = new Receiver<T>() {
            @Override
            public void accept(T message) {
                d.send(f.convert(message));
            }
        };
        this.add(r);

        if (!history.isEmpty()) {
            List<S> converted = new ArrayList<>(history.size());
            for (T h : history) {
                converted.add(f.convert(h));
            }
            d.sendAll(converted);
        }
    }

}
