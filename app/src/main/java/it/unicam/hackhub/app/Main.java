package it.unicam.hackhub.app;

import it.unicam.hackhub.dto.*;
import it.unicam.hackhub.model.*;
import it.unicam.hackhub.model.hackathon.*;
import it.unicam.hackhub.model.stato.*;
import it.unicam.hackhub.repository.*;
import it.unicam.hackhub.service.*;
import it.unicam.hackhub.exceptions.*;

import java.util.Set;

public class Main {

    protected Team team;
    private TeamService teamService;
    private TeamRepository teamRepository;

    private Utente utente;
    protected Set<Utente> utenti;
    private UtenteService utenteService;
    private NuovoUtenteDto nuovoUtenteDto;
    private UtenteRepository utenteRepository;

    private Hackathon hackathon;
    private HackathonService hackathonService;
    private HackatonRepository hackatonRepository;
    private HackathonBuilder hackathonBuilder;

    public static void main(String[] args) {

    }


}
