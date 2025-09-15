package org.example.pasien.Service.Implements;

import org.example.pasien.Entity.Queue;
import org.example.pasien.Factory.EntityFactory;
import org.example.pasien.Mapper.QueueMapper;
import org.example.pasien.Service.QueueService;
import org.example.pasien.Strategy.QueueProcessingStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QueueServiceImpl implements QueueService {

    @Autowired
    private QueueMapper queueMapper;

    @Override
    public Queue createQueue(Queue queue) {
        queueMapper.addQueue(queue);
        System.out.println("Creating queue: " + queue.getQueueId()); //add decorator
        return queue;
    }

    @Override
    public Queue getQueueByQueueId(Integer queueId) {
        return queueMapper.getQueueByQueueId(queueId);
    }

    @Override
    public Queue getQueueByPatientId(String patientId) {
        return queueMapper.getQueueByPatientId(patientId);
    }

    @Override
    public void updateQueue(Queue queue) {
        queueMapper.updateQueue(queue);
    }

    @Override
    public void deleteQueue(Integer queueId) {
        queueMapper.deleteQueue(queueId);
    }

    //Factory
    @Autowired
    private EntityFactory<Queue> queueFactory;

    @Override
    public Queue createQueueFromFactory() {
        return queueFactory.createEntity();
    }

    //Strategy
    @Autowired
    private QueueProcessingStrategy strategy;

    public QueueServiceImpl(QueueProcessingStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public void processQueue(Queue queue) {
        strategy.processQueue(queue);
        System.out.println("Processing queue: " + queue.getQueueId()); //add decorator
    }
}
