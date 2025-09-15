package org.example.pasien.Observer;

import java.util.ArrayList;
import java.util.List;

public class EmailNotificationManager implements Email {
    private List<Email> observers = new ArrayList<>();

    @Override
    public void registerObserver(Email observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(Email observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Email observer : observers) {
            observer.update();
        }
    }

    @Override
    public void update() {

    }

}
