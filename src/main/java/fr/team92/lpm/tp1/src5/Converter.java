package fr.team92.lpm.tp1.src5;

/**
 * Une interface qui définit une opération de conversion d'un objet d'un type T à un autre type S.
 * @param <T> Le type de l'objet source (à partir duquel convertir).
 * @param <S> Le type de l'objet cible (vers lequel convertir).
 */
public interface Converter<T, S> {
     /**
     * Convertit un objet du type T en un objet du type S.
     * @param t l'objet à convertir.
     * @return l'objet converti de type S.
     */ 
    S convert(T t);
}