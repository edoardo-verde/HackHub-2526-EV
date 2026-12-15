package it.unicam.hackhub.controller;

import it.unicam.hackhub.app.UtenteCorrente;
import it.unicam.hackhub.dto.request.NuovoInvitoDto;
import it.unicam.hackhub.dto.response.InvitoDto;
import it.unicam.hackhub.service.InvitoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inviti")
public class InvitoController {
    private final InvitoService invitoService;
    private final UtenteCorrente utenteCorrente;

    public InvitoController(InvitoService invitoService, UtenteCorrente utenteCorrente){
        this.invitoService = invitoService;
        this.utenteCorrente = utenteCorrente;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public InvitoDto invita(@Valid @RequestBody NuovoInvitoDto dto){
        return InvitoDto.da(invitoService.invita(dto.usernameInvitato(), utenteCorrente.get()));
    }

    @GetMapping("/ricevuti")
    public List<InvitoDto> ricevuti(){
        return invitoService.getInvitiRicevuti(utenteCorrente.get()).stream().map(InvitoDto::da).toList();
    }

    @PostMapping("/{id}/accetta")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void accetta(@PathVariable Long id){
        invitoService.accettaInvito(id, utenteCorrente.get());
    }

    @PostMapping("/{id}/rifiuta")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void rifiuta(@PathVariable Long id){
        invitoService.rifiutaInvito(id, utenteCorrente.get());
    }
}
