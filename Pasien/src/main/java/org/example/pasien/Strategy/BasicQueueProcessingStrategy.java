package org.example.pasien.Strategy;

import org.example.pasien.Entity.Queue;
import org.springframework.stereotype.Component;

@Component
public class BasicQueueProcessingStrategy implements QueueProcessingStrategy {
    @Override
    public void processQueue(Queue queue) {
        // Basic processing logic
        System.out.println("Basic processing for queue: " + queue.getQueueId());
    }
}
