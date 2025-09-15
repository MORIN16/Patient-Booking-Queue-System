package org.example.pasien.Decorator;

import org.example.pasien.Service.QueueService;
import org.example.pasien.Service.Implements.QueueServiceImpl;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QueueServiceConfig {

    public QueueService queueService(QueueServiceImpl queueServiceImpl) {
        return new QueueServiceDecorator(queueServiceImpl);
    }
}

