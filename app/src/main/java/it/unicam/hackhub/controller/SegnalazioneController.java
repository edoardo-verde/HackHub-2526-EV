package it.unicam.hackhub.controller;

import it.unicam.hackhub.app.UtenteCorrente;
import it.unicam.hackhub.dto.request.NuovaSegnalazioneDto;
import it.unicam.hackhub.dto.response.SegnalazioneDto;
import it.unicam.hackhub.service.SegnalazioneService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SegnalazioneController {
    private final SegnalazioneService segnalazioneService;
    private final UtenteCorrente utenteCorrente;

    public SegnalazioneController(SegnalazioneService segnalazioneService, UtenteCorrente utenteCorrente){
        this.segnalazioneService = segnalazioneService;
        this.utenteCorrente = utenteCorrente;
    }

    @PostMapping("/segnalazioni")
    @ResponseStatus(HttpStatus.CREATED)
    public SegnalazioneDto segnala(@Valid @RequestBody NuovaSegnalazioneDto dto){
        return SegnalazioneDto.da(segnalazioneService.segnala(dto, utenteCorrente.get()));
    }

    @GetMapping("/hackathons/{idHackathons}/segnalazioni")
    public List<SegnalazioneDto> segnalazioni(@PathVariable Long idHackathon){
        return segnalazioneService.getSegnalazioni(idHackathon, utenteCorrente.get())
                .stream().map(SegnalazioneDto::da).toList();
    }

    @PostMapping("/segnalazioni/{id}/accetta")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void accetta(@PathVariable Long id){
        segnalazioneService.accettaSegnalazione(id, utenteCorrente.get());
    }

    @PostMapping("/segnalazioni/{id}/respingi")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void respingi(@PathVariable Long id){
        segnalazioneService.respingiSegnalazione(id, utenteCorrente.get());
    }
}
