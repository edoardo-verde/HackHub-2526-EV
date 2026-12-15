package it.unicam.hackhub.service;

import it.unicam.hackhub.model.Invito;
import it.unicam.hackhub.model.stato.StatoInvito;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.repository.InvitoRepository;
import it.unicam.hackhub.repository.UtenteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

@Service
@Transactional
public class InvitoService{
    private final InvitoRepository invitoRepository;
    private final UtenteRepository utenteRepository;

    public InvitoService(InvitoRepository invitoRepository, UtenteRepository utenteRepository) {
        this.invitoRepository = Objects.requireNonNull(invitoRepository);
        this.utenteRepository = Objects.requireNonNull(utenteRepository);
    }

    public Invito invita(String usernameInvitato, Utente mittente){
        Invito invito = new Invito(mittente, utenteRepository.findByUsername(usernameInvitato)
                .orElseThrow(() -> new NoSuchElementException("Utente non trovato.")));
        invitoRepository.save(invito);
        return invito;
    };

    public void accettaInvito(Long idInvito, Utente richiedente) {
        invitoRepository.trova(idInvito).accettaInvito(richiedente);
    };

    public void rifiutaInvito(Long idInvito, Utente richiedente) {
        invitoRepository.trova(idInvito).rifiutaInvito(richiedente);
    };

    @Transactional(readOnly = true)
    public List<Invito> getInvitiRicevuti(Utente richiedente, StatoInvito stato){
        return invitoRepository.findByInvitatoAndStato(richiedente, StatoInvito.PENDENTE);
    }
}
