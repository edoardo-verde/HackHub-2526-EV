package it.unicam.hackhub.controller;

import it.unicam.hackhub.app.UtenteCorrente;
import it.unicam.hackhub.dto.request.NuovaCallDto;
import it.unicam.hackhub.dto.request.NuovaRichiestaSupportoDto;
import it.unicam.hackhub.dto.response.CallDto;
import it.unicam.hackhub.dto.response.RichiestaSupportoDto;
import it.unicam.hackhub.service.SupportoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SupportoController {
    private final SupportoService supportoService;
    private final UtenteCorrente utenteCorrente;

    public SupportoController(SupportoService supportoService, UtenteCorrente utenteCorrente){
        this.supportoService = supportoService;
        this.utenteCorrente = utenteCorrente;
    }

    @PostMapping("/supporto/richieste")
    @ResponseStatus(HttpStatus.CREATED)
    public RichiestaSupportoDto richiedi(@Valid @RequestBody NuovaRichiestaSupportoDto dto){
        return RichiestaSupportoDto.da(supportoService.richiediSupporto(utenteCorrente.get(), dto));
    }

    @GetMapping("/hackathons/{idHackathon}/richieste")
    public List<RichiestaSupportoDto> richieste(@PathVariable Long idHackathon) {
        return supportoService.getRichieste(idHackathon, utenteCorrente.get())
                .stream().map(RichiestaSupportoDto::da).toList();
    }

    @PostMapping("/supporto/richieste/{id}/call")
    @ResponseStatus(HttpStatus.CREATED)
    public CallDto proponiCall(@PathVariable Long id, @Valid @RequestBody NuovaCallDto dto){
        return CallDto.da(supportoService.proponiCall(id, utenteCorrente.get(), dto));
    }
}
