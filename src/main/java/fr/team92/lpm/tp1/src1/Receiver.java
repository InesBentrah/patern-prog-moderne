package fr.team92.lpm.tp1.src1;


public interface Receiver<T> {
    void accept(T message);
}