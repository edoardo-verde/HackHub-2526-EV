package it.unicam.hackhub.controller;

import it.unicam.hackhub.app.UtenteCorrente;
import it.unicam.hackhub.dto.response.HackathonDto;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.stato.StatoHackathon;
import it.unicam.hackhub.service.HackathonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hackathons")
public class HackathonController {
    private final HackathonService hackathonService;
    private final UtenteCorrente utenteCorrente;

    public HackathonController(HackathonService hackathonService, UtenteCorrente utenteCorrente){
        this.hackathonService = hackathonService;
        this.utenteCorrente = utenteCorrente;
    }

    // Metodi visibili da ogni utente

    @GetMapping
    public List<HackathonDto> elenco(@RequestParam(required = false) String stato){
        List<Hackathon> hackathon = (stato == null)
                ? hackathonService.elencaTutti()
                : hackathonService.elencaPerStato(StatoHackathon.daCodice(stato));
        return hackathon.stream().map(HackathonDto::da).toList();
    }

    @GetMapping("/{id}")
    public HackathonDto dettaglio(@PathVariable Long id) {
        return HackathonDto.da(hackathonService.getHackathon(id));
    }

    //Metodi visibili solo con login
}
