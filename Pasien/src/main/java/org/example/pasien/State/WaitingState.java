package org.example.pasien.State;

import org.example.pasien.Entity.Queue;

public class WaitingState implements QueueState{

    @Override
    public void processQueue(Queue queue) {
        queue.setStatus("Waiting");
    }

    @Override
    public void markAsFinished(Queue queue) {
        queue.setStatus("Finished");
    }
}
