package it.unicam.hackhub.controller;

import it.unicam.hackhub.app.UtenteCorrente;
import it.unicam.hackhub.dto.request.DatiPagamentoDto;
import it.unicam.hackhub.dto.request.NuovoTeamDto;
import it.unicam.hackhub.dto.response.TeamDto;
import it.unicam.hackhub.service.TeamService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/team")
public class TeamController {
    private final TeamService teamService;
    private final UtenteCorrente utenteCorrente;

    public TeamController(TeamService teamService, UtenteCorrente utenteCorrente){
        this.teamService = teamService;
        this.utenteCorrente = utenteCorrente;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TeamDto crea(@Valid @RequestBody NuovoTeamDto dto){
        return TeamDto.da(teamService.creaTeam(dto, utenteCorrente.get()));
    }

    @PostMapping("/abbandona")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void abbandona(@RequestHeader("X-Utente-Id") Long idUtente){
        teamService.abbandonaTeam(utenteCorrente.get());
    }

    @PutMapping("/dati-pagamento")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void impostaDatiPagamento(@RequestHeader("X-Utente-Id") Long idUtente, @RequestBody DatiPagamentoDto dto){
        teamService.impostaDatiPagamento(utenteCorrente.get(), dto);
    }
}
