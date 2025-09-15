package org.example.pasien.Decorator;

import org.example.pasien.Entity.Queue;
import org.example.pasien.Service.QueueService;

public class QueueServiceDecorator implements QueueService {

    private QueueService queueService;

    public QueueServiceDecorator(QueueService queueService) {
        this.queueService = queueService;
    }

    @Override
    public Queue createQueue(Queue queue) {
        login("Maureen", "123");
        Queue createdQueue = queueService.createQueue(queue);
        logout("Maureen", "123");
        return createdQueue;
    }

    @Override
    public Queue getQueueByQueueId(Integer queueId) {
        return null;
    }

    @Override
    public void processQueue(Queue queue) {
        login("Maureen", "123");
        queueService.processQueue(queue);
        logout("Maureen", "123");
    }

    @Override
    public Queue getQueueByPatientId(String patientId) {
        return queueService.getQueueByPatientId(patientId);
    }

    @Override
    public void updateQueue(Queue queue) {

    }

    @Override
    public void deleteQueue(Integer queueId) {

    }

    @Override
    public Queue createQueueFromFactory() {
        return queueService.createQueueFromFactory();
    }

    public void login(String name, String password) {
        System.out.println(name + " login to the system!");
        System.out.println("Pass: " + password);
    }

    public void logout(String name, String password) {
        System.out.println(name + " logout from the system!");
        System.out.println("Pass: " + password);
    }
}

