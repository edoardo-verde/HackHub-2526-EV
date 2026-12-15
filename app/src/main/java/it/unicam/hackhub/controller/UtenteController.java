package it.unicam.hackhub.controller;

import it.unicam.hackhub.app.UtenteCorrente;
import it.unicam.hackhub.dto.request.LoginDto;
import it.unicam.hackhub.dto.request.NuovoUtenteDto;
import it.unicam.hackhub.dto.response.UtenteDto;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.service.UtenteService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/utenti")
public class UtenteController {
    private final UtenteService utenteService;
    private final UtenteCorrente utenteCorrente;

    public UtenteController(UtenteService utenteService, UtenteCorrente utenteCorrente){
        this.utenteService = utenteService;
        this.utenteCorrente = utenteCorrente;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UtenteDto registra(@Valid @RequestBody NuovoUtenteDto dto){
        return UtenteDto.da(utenteService.registraUtente(dto));
    }

    @PostMapping("/login")
    public UtenteDto login(@RequestBody LoginDto dto){
        Utente utente = utenteService.login(dto.username(), dto.password());
        utenteCorrente.accedi(utente);
        return UtenteDto.da(utente);
    }

    @PostMapping("/logout")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void logout() {
        utenteCorrente.esci();
    }

    @GetMapping("/me")
    public UtenteDto profilo(){
        return UtenteDto.da(utenteCorrente.get());
    }
}
