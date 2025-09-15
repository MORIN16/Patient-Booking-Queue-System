package org.example.pasien.State;

import org.example.pasien.Entity.Queue;

public interface QueueState {
    void processQueue(Queue queue);
    void markAsFinished(Queue queue);
}
