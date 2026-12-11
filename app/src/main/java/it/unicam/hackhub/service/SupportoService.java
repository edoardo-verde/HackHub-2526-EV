package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.NuovaCallDto;
import it.unicam.hackhub.dto.NuovaRichiestaSupportoDto;
import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.integration.calendar.CalendarService;
import it.unicam.hackhub.integration.calendar.PrenotazioneCalendar;
import it.unicam.hackhub.model.Call;
import it.unicam.hackhub.model.RichiestaSupporto;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.repository.CallRepository;
import it.unicam.hackhub.repository.HackatonRepository;
import it.unicam.hackhub.repository.RichiestaSupportoRepository;

import java.time.Duration;
import java.util.Objects;
import java.util.Set;

public class SupportoService {
    private final RichiestaSupportoRepository richieste;
    private final CallRepository calls;
    private final HackatonRepository hackathons;
    private final CalendarService calendar;

    public SupportoService(RichiestaSupportoRepository richieste, CallRepository calls, HackatonRepository hackathons,
                           CalendarService calendar){
        this.richieste = Objects.requireNonNull(richieste);
        this.calls = Objects.requireNonNull(calls);
        this.hackathons = Objects.requireNonNull(hackathons);
        this.calendar = Objects.requireNonNull(calendar);
    }

    public RichiestaSupporto richiediSupporto(Utente membro, NuovaRichiestaSupportoDto dto) {
        RichiestaSupporto r = new RichiestaSupporto(membro, dto.descrizione());
        richieste.addElement(r);
        return r;
    }

    public Set<RichiestaSupporto> getRichieste(Long idHackathon, Utente mentore) {
        Hackathon h = hackathons.getById(idHackathon);
        if (!h.getMentori().contains(mentore))
            throw new AccessoNegatoException("Solo i mentori dell'hackathon vedono le richieste.");
        return richieste.getByHackathon(h);
    }

    public Call proponiCall(Long idRichiesta, Utente mentore, NuovaCallDto dto) {
        RichiestaSupporto r = richieste.getById(idRichiesta);
        r.verificaGestibileDa(mentore);
        PrenotazioneCalendar p = calendar.prenota(
                mentore, r.getTeam(), dto.inizio(), Duration.ofMinutes(dto.durataMinuti()));
        Call call = r.registraCall(mentore, p);
        calls.addElement(call);
        return call;
    }


}
