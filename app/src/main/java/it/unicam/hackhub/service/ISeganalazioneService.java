package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovaSegnalazioneDto;
import it.unicam.hackhub.model.Utente;

public interface ISeganalazioneService {
    void segnala(NuovaSegnalazioneDto dto, Utente richiedente);
    void accettaSegnalazione(Long idSegnalazione, Utente richiedente);
    void respingiSegnalazione(Long idSegnalazione, Utente richiedente);
}
