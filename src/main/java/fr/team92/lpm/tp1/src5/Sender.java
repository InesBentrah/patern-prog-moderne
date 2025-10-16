package fr.team92.lpm.tp1.src5;

import java.util.ArrayList;
import java.util.List;

import fr.team92.lpm.tp1.src1.Receiver;

/**
 * Un Sender qui envoie des messages à des récepteurs et qui peut être chaîné à d'autres Senders pour propager les messages après conversion.
 * Lorsqu'un chaînage est créé, l'historique des messages du Sender source est également converti et envoyé au Sender de destination.
 * @param <T> Le type de message que ce Sender gère.
 */
public class Sender<T> {

    private final List<Receiver<? super T>> subscribers = new ArrayList<>();
    private final List<T> history = new ArrayList<>();

    /**
     * Ajoute un récepteur (subscriber) à la liste d'abonnés.
     * Le récepteur, s'il n'y est pas déjà, sera notifié des futurs messages.
     * @param subscriber Le récepteur à ajouter.
     * @return true si le récepteur a été ajouté, sinon false.
     */
    public boolean add(Receiver<? super T> subscriber) {
        if (!subscribers.contains(subscriber)) {
            subscribers.add(subscriber);
            return true;
        }
        return false;
    }

    /**
     * Supprime un récepteur de la liste d'abonnés.
     * @param subscriber Le récepteur à supprimer.
     * @return true si le récepteur a été supprimé, sinon false.
     */
    public boolean remove(Receiver<? super T> subscriber) {
        return subscribers.remove(subscriber);
    }

    /**
     * Envoie un message à tous les récepteurs abonnés. Le message est également ajouté à l'historique du Sender.
     * @param message Le message à envoyer.
     */
    public void send(T message) {
        history.add(message);
        for (Receiver<? super T> subscriber : subscribers) {
            subscriber.accept(message);
        }
    }

    /**
     * Envoie une liste de messages à tous les récepteurs abonnés.
     * @param msgs Une liste de messages à envoyer.
     */
    public void sendAll(List<? extends T> msgs) {
        for (T msg : msgs) {
            send(msg);
        }
    }

    /**
     * Récupère les n derniers messages de l'historique et les ajoute à la liste fournie.
     * @param msgs La liste dans laquelle ajouter les messages de l'historique.
     * @param n Le nombre de messages à récupérer depuis la fin de l'historique.
     * @throws IllegalArgumentException si la liste msgs est nulle ou si n est négatif.
     */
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

    /**
     * Chaîne ce Sender à un autre Sender de destination. Un Receiver interne est créé et abonné à ce Sender.
     * Lorsque ce Receiver reçoit un message, il utilise le Converter fourni pour transformer le message, puis l'envoie au Sender de destination d.
     * L'historique complet de ce Sender est immédiatement converti et envoyé au Sender de destination.
     * @param <S> Le type de message du Sender de destination.
     * @param d Le Sender de destination à qui envoyer les messages convertis.
     * @param f Le Converter utilisé pour transformer les messages de type T en type S.
     * @throws IllegalArgumentException si le Sender ou le Converter sont nuls.
     */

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
