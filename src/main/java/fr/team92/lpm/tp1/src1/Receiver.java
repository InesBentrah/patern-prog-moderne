package fr.team92.lpm.tp1.src1;

/**
 * Interface générique représentant un récepteur de messages
 * @param <T> Le type de message que le Receiver peut accepter
 */
public interface Receiver<T> {

    /**
     * Accepte un message
     * @param message Le message à accepter
     */
    void accept(T message);
}