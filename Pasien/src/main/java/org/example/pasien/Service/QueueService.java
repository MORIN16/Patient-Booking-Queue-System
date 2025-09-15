package org.example.pasien.Service;

import org.example.pasien.Entity.Queue;

public interface QueueService {
    Queue createQueue(Queue queue);
    Queue getQueueByQueueId(Integer queueId);
    Queue getQueueByPatientId(String patientId);
    public void updateQueue(Queue queue);
    public void deleteQueue(Integer queueId);
    Queue createQueueFromFactory();
    void processQueue(Queue queue);
}
