package org.example;

public class SubscriberAction {package se.lexicon;
    @FunctionalInterface
    public interface SubscriberAction {

        void run(Subscriber subscriber);
    }
}
