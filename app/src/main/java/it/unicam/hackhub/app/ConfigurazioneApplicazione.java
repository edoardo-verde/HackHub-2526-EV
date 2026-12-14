package it.unicam.hackhub.app;

import it.unicam.hackhub.integration.calendar.CalendarAdapter;
import it.unicam.hackhub.integration.calendar.CalendarEsternoApi;
import it.unicam.hackhub.integration.calendar.CalendarService;
import it.unicam.hackhub.integration.pagamento.PagamentoAdapter;
import it.unicam.hackhub.integration.pagamento.PagamentoEsternoApi;
import it.unicam.hackhub.integration.pagamento.SistemaPagamento;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.ZoneId;

@Configuration
public class ConfigurazioneApplicazione {

    @Bean
    public Clock clock(){
        return Clock.system(ZoneId.of("Europe/Rome"));
    }

    @Bean
    public CalendarService calendarService(){
        return new CalendarAdapter(new CalendarEsternoApi());
    }

    @Bean
    public SistemaPagamento sistemaPagamento(){
        return new PagamentoAdapter(new PagamentoEsternoApi());
    }
}