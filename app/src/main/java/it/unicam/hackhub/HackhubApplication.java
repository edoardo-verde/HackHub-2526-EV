package it.unicam.hackhub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Classe principale di avvio dell'applicazione Spring Boot HackHub.
 * Abilita la configurazione automatica, la scansione dei componenti e l'avvio
 * del contesto applicativo.
 */
@SpringBootApplication
@EnableScheduling
public class HackhubApplication {

    /**
     * Punto di ingresso principale dell'applicazione Java.
     *
     * @param args eventuali argomenti passati da riga di comando all'avvio
     */
    public static void main(String[] args) {
        SpringApplication.run(HackhubApplication.class, args);
    }
}
