package org.example.pasien.Factory;

import org.example.pasien.Entity.Queue;
import org.springframework.stereotype.Component;

@Component
public class QueueFactory implements EntityFactory<Queue> {
    @Override
    public Queue createEntity() {
        // create Queue instance
        return new Queue();
    }
}
