package org.example.pasien.State;

import org.example.pasien.Entity.Queue;

public class QueueContex {
    private QueueState currentState;

    public QueueContex(QueueState currentState) {
        this.currentState = currentState;
    }

    public void setState(QueueState state) {
        this.currentState = state;
    }

    public void processQueue(Queue queue) {
        currentState.processQueue(queue);
    }

    public void markAsFinished(Queue queue) {
        currentState.markAsFinished(queue);
    }
}
