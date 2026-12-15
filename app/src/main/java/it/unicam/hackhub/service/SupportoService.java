package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.request.NuovaCallDto;
import it.unicam.hackhub.dto.request.NuovaRichiestaSupportoDto;
import it.unicam.hackhub.integration.calendar.CalendarService;
import it.unicam.hackhub.integration.calendar.PrenotazioneCalendar;
import it.unicam.hackhub.model.Call;
import it.unicam.hackhub.model.RichiestaSupporto;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.repository.CallRepository;
import it.unicam.hackhub.repository.HackathonRepository;
import it.unicam.hackhub.repository.RichiestaSupportoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.util.Objects;
import java.util.Set;

@Service
@Transactional
public class SupportoService {
    private final RichiestaSupportoRepository richieste;
    private final CallRepository calls;
    private final HackathonRepository hackathons;
    private final CalendarService calendar;

    public SupportoService(RichiestaSupportoRepository richieste, CallRepository calls, HackathonRepository hackathons,
                           CalendarService calendar){
        this.richieste = Objects.requireNonNull(richieste);
        this.calls = Objects.requireNonNull(calls);
        this.hackathons = Objects.requireNonNull(hackathons);
        this.calendar = Objects.requireNonNull(calendar);
    }

    public RichiestaSupporto richiediSupporto(Utente membro, NuovaRichiestaSupportoDto dto) {
        RichiestaSupporto r = new RichiestaSupporto(membro, dto.descrizione());
        richieste.save(r);
        return r;
    }

    @Transactional(readOnly = true)
    public Set<RichiestaSupporto> getRichieste(Long idHackathon, Utente mentore) {
        Hackathon h = hackathons.trova(idHackathon);
        h.verificaMentore(mentore);
        return richieste.findByHackathon(h);
    }

    public Call proponiCall(Long idRichiesta, Utente mentore, NuovaCallDto dto) {
        RichiestaSupporto r = richieste.trova(idRichiesta);
        r.verificaGestibileDa(mentore);
        PrenotazioneCalendar p = calendar.prenota(
                mentore, r.getTeam(), dto.inizio(), Duration.ofMinutes(dto.durataMinuti()));
        Call call = r.registraCall(mentore, p);
        calls.save(call);
        return call;
    }


}
