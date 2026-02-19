package com.example.demo_datidb.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.example.demo_datidb.entity.Messaggio;
import com.example.demo_datidb.repository.MessaggioRepository;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(MessaggioRepository repository) {
        return args -> {
            repository.save(new Messaggio("Ciao dal database!"));
        };
    }
}