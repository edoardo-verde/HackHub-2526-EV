package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Segnalazione;
import it.unicam.hackhub.model.hackathon.Hackathon;

import java.util.Set;

public class SegnalazioneRepository extends Repository<Segnalazione>{

    public Set<Segnalazione> getByHackathon(Hackathon hackathon){
        return getStreamToSet(s -> s.getHackathon().equals(hackathon));
    }
}
