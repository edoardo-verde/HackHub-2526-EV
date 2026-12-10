package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Segnalazione;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.stato.StatoSegnalazione;

import java.util.Set;

public class SegnalazioneRepository extends Repository<Segnalazione>{
    public SegnalazioneRepository(){super();}

    public SegnalazioneRepository(Set<Segnalazione> repository){super(repository);}

    @Override
    public void save() {
        //TODO metodo per salvare in db
    }

    public Set<Segnalazione> getByHackathon(Hackathon hackathon){
        return getStreamToSet(s -> s.getHackathon().equals(hackathon));
    }

    public Set<Segnalazione> getByTeam(Team team){
        return getStreamToSet(s -> s.getTeam().equals(team));
    }

    public Set<Segnalazione> getByStato(StatoSegnalazione stato){
        return getStreamToSet(s -> s.getStatoSegnalazione() == stato);
    }

    public Set<Segnalazione> getByMentore(Utente mentore){
        return getStreamToSet(s -> s.getMentore().equals(mentore));
    }
}
