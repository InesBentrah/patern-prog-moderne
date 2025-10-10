package fr.team92.lpm.tp1.src3;

import java.util.ArrayList;
import java.util.List;

import fr.team92.lpm.tp1.src1.Receiver;
import fr.team92.lpm.tp1.src2.Sender;

public class FilteringSenderByInheritance<T> extends Sender<T> {

    private final List<FilterReceiver<T>> filters = new ArrayList<>();

    public boolean add(Receiver<? super T> receiver, Filter<? super T> filter) {
        boolean added = super.add(receiver);
        if (added) {
            filters.add(new FilterReceiver<>(receiver, filter));
        }
        return added;
    }

    @Override
    public void send(T message) {
        for (FilterReceiver<T> fr : filters) {
            if (fr.filter().test(message)) {
                fr.receiver().accept(message);
            }
        }
    }

}