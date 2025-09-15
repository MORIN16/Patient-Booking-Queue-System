package org.example.pasien.Observer;

public interface Email {
    void registerObserver(Email observer);
    void removeObserver(Email observer);
    void notifyObservers();

    void update();
}
