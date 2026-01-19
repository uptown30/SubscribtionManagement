package org.example;

public class SubcriberFilter {package se.lexicon;
    @FunctionalInterface
    public interface SubscriberFilter {

        boolean matches(Subscriber subscriber);
    }
}
