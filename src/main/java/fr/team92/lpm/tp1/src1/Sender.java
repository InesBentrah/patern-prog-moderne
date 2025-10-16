package fr.team92.lpm.tp1.src1;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe générique représentant un émetteur de messages
 * @param <T> Le type de message que le Sender peut envoyer
 */
public class Sender<T> {

    /**
     * Liste des abonnés au Sender
     */
    private final List<Receiver<T>> subscribers = new ArrayList<>();

    /**
     * Ajoute un abonné au Sender
     * @param subscriber L'abonné à ajouter
     * @return true si l'abonné a été ajouté, false s'il était déjà présent
     */
    public boolean add(Receiver<T> subscriber) {
        if (!subscribers.contains(subscriber)) {
            subscribers.add(subscriber);
            return true;
        }
        return false;
    }

    /**
     * Retire un abonné du Sender
     * @param subscriber L'abonné à retirer
     * @return true si l'abonné a été retiré, false s'il n'était pas présent
     */
    public boolean remove(Receiver<T> subscriber) {
        return subscribers.remove(subscriber);
    }

    /**
     * Envoie un message à tous les abonnés
     * @param message Le message à envoyer
     */
    public void send(T message) {
        for (Receiver<T> subscriber : subscribers) {
            subscriber.accept(message);
        }
    }
}
