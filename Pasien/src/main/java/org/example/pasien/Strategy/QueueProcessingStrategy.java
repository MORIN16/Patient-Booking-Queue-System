    package org.example.pasien.Strategy;

    import org.example.pasien.Entity.Queue;

    public interface QueueProcessingStrategy {
        void processQueue(Queue queue);
    }
