package fr.team92.lpm.tp1.src3;

import fr.team92.lpm.tp1.src1.Receiver;

public record FilterReceiver<T>(Receiver<? super T> receiver, Filter<? super T> filter) {}