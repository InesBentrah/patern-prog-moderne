package fr.team92.lpm.tp1.src2;


import java.util.ArrayList;
import java.util.List;

import fr.team92.lpm.tp1.src1.Receiver;

/**
 * Classe générique représentant un émetteur de messages
 * @param <T> Le type de message que le Sender peut envoyer
 */
public class Sender<T> {
    /**
     * Liste des abonnés au Sender
     */
    private final List<Receiver<? super T>> subscribers = new ArrayList<>();
    /**
     * Historique des messages envoyés par le Sender
     */
    private final List<T> history = new ArrayList<>();

    /**
     * Ajoute un abonné au Sender
     * @param subscriber L'abonné à ajouter
     * @return true si l'abonné a été ajouté, false s'il était déjà présent
     */
    public boolean add(Receiver<? super T> subscriber) {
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
    public boolean remove(Receiver<? super T> subscriber) {
        return subscribers.remove(subscriber);
    }


    /**
     * Envoie un message à tous les abonnés
     * @param message Le message à envoyer
     */
    public void send(T message) {
        history.add(message);
        for (Receiver<? super T> subscriber : subscribers) {
            subscriber.accept(message);
        }
    }

    /**
     * Envoie une liste de messages à tous les récepteurs abonnés.
     * @param msgs Une liste de messages de type T ou de n'importe quel sous-typeà envoyer .
     */
    public void sendAll(List<? extends T> msgs) {
        for (T msg : msgs) {
            send(msg);
        }
    }

    /**
     * Récupère les n derniers messages de l'historique et les ajoute à la liste fournie.
     * Si n est supérieur à la taille de l'historique, tout l'historique est copié.
     * @param msgs La liste dans laquelle ajouter les messages.
     * @param n Le nombre de messages à récupérer depuis la fin de l'historique.
     * @throws IllegalArgumentException si la liste msgs est nulle ou si n est négatif.
     */
    public void getHistory(List<? super T> msgs, int n){
        if (n < 0 || msgs == null) {
            throw new IllegalArgumentException("La liste ne peut pas être nulle et n doit être positif.");
        }
        if (n > history.size()) {
            msgs.addAll(history);
        } else {
            msgs.addAll(history.subList(history.size() - n, history.size()));
        }
    }

    /**
     * Retourne la taille actuelle de l'historique des messages.
     * @return Le nombre total de messages dans l'historique.
     */
    public int getHistorySize() {
        return history.size();
    }

}