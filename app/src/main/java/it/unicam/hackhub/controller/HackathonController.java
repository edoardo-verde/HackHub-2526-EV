package it.unicam.hackhub.controller;

import it.unicam.hackhub.app.UtenteCorrente;
import it.unicam.hackhub.dto.request.NuovoHackathonDto;
import it.unicam.hackhub.dto.request.NuovoMentoreDto;
import it.unicam.hackhub.dto.request.ProclamazioneDto;
import it.unicam.hackhub.dto.response.HackathonDto;
import it.unicam.hackhub.dto.response.PagamentoDto;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.stato.StatoHackathon;
import it.unicam.hackhub.service.HackathonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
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

    @GetMapping("/staff")
    public List<HackathonDto> comeStaff(){
        return hackathonService.getHackathonDoveStaff(utenteCorrente.get())
                .stream().map(HackathonDto::da).toList();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public HackathonDto crea(@Valid @RequestBody NuovoHackathonDto dto){
        return HackathonDto.da(hackathonService.creaHackathon(dto, utenteCorrente.get()));
    }

    @PostMapping("/{id}/mentori")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void aggiungiMentore(@PathVariable Long id, @Valid @RequestBody NuovoMentoreDto dto){
        hackathonService.aggiungiMentore(id, utenteCorrente.get(), dto.mentoreUsername());
    }

    @PostMapping("/{id}/iscrizioni")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void iscriviTeam(@PathVariable Long id){
        hackathonService.iscriviTeam(id, utenteCorrente.get());
    }

    @PostMapping("/{id}/vincitore")
    public PagamentoDto proclamaVincitore(@PathVariable Long id, @Valid @RequestBody ProclamazioneDto dto){
        return PagamentoDto.da(hackathonService.proclamaVincitore(id, utenteCorrente.get(), dto.idTeam()));
    }
}
