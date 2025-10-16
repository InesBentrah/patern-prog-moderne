package fr.team92.lpm.tp1.src1;


/**
 * Représente un message de type spécifique (Journal) contenant un article textuel.
 * 
 * Ce type peut être utilisé comme message générique transmis par un Sender lors de la distribution d'évènements.
 *
 * @param article le contenu textuel de l'article
 */
public record Journal(String article) {}