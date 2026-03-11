package com.example.productcatalog.config;

import com.example.productcatalog.model.Producer;
import com.example.productcatalog.repository.ProducerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProducerRepository producerRepository;

    public DataInitializer(ProducerRepository producerRepository) {
        this.producerRepository = producerRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (producerRepository.count() == 0){
            Producer p1 = new Producer();
            p1.setName("Samsung");

            Producer p2 = new Producer();
            p2.setName("Lenovo");

            Producer p3 = new Producer();
            p3.setName("Dell");

            Producer p4 = new Producer();
            p4.setName("HP");

            producerRepository.save(p1);
            producerRepository.save(p2);
            producerRepository.save(p3);
            producerRepository.save(p4);
        }
    }
}