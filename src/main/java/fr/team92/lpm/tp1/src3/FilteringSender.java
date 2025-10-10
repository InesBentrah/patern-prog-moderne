package fr.team92.lpm.tp1.src3;

import java.util.ArrayList;
import java.util.List;

import fr.team92.lpm.tp1.src1.Receiver;

public class FilteringSender<T> {

    private final List<FilterReceiver<T>> subscribers = new ArrayList<>();

    public boolean add(FilterReceiver<T> subscriber) {
        if (!subscribers.contains(subscriber)) {
            subscribers.add(subscriber);
            return true;
        }
        return false;
    }

    public boolean add(Filter<T> filter, Receiver<T> receiver) {
        return add(new FilterReceiver<>(receiver, filter));
    }

    public boolean remove(FilterReceiver<T> subscriber) {
        if (subscribers.contains(subscriber)) {
            subscribers.remove(subscriber);
            return true;
        }
        return false;
    }

    public void send(T message) {
        for (FilterReceiver<T> subscriber : subscribers) {
            if (subscriber.filter().test(message)) {
                subscriber.receiver().accept(message);
            }
        }
    }

}
