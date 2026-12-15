package it.unicam.hackhub.controller;

import it.unicam.hackhub.app.UtenteCorrente;
import it.unicam.hackhub.dto.request.NuovaSottomissioneDto;
import it.unicam.hackhub.dto.request.NuovaValutazioneDto;
import it.unicam.hackhub.dto.response.SottomissioneDto;
import it.unicam.hackhub.service.SottomissioneService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hackathons/{idHackathon}/sottomissioni")
public class SottomissioneController {
    private final SottomissioneService sottomissioneService;
    private final UtenteCorrente utenteCorrente;

    public SottomissioneController(SottomissioneService sottomissioneService, UtenteCorrente utenteCorrente){
        this.sottomissioneService = sottomissioneService;
        this.utenteCorrente = utenteCorrente;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SottomissioneDto invia(@PathVariable Long idHackathon, @Valid @RequestBody NuovaSottomissioneDto dto){
        return SottomissioneDto.da(sottomissioneService.invia(idHackathon, utenteCorrente.get(), dto));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void aggiorna(@PathVariable Long idHackathon, @Valid @RequestBody NuovaSottomissioneDto dto){
        sottomissioneService.aggiorna(idHackathon, utenteCorrente.get(), dto);
    }

    @GetMapping
    public List<SottomissioneDto> elenco(@PathVariable Long idHackathon){
        return sottomissioneService.getSottomissioni(idHackathon, utenteCorrente.get())
                .stream().map(SottomissioneDto::da).toList();
    }

    @PostMapping("/{idSottomissione}/valutazione")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void valuta(@PathVariable Long idHackathon, @PathVariable Long idSottomissione,
                       @Valid @RequestBody NuovaValutazioneDto dto){
        sottomissioneService.valuta(idHackathon, idSottomissione, utenteCorrente.get(), dto);
    }
}
