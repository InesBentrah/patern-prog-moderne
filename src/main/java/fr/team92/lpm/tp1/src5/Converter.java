package fr.team92.lpm.tp1.src5;

public interface Converter<T, S> {
    S convert(T t);
}