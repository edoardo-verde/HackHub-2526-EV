package it.unicam.hackhub.service;

import it.unicam.hackhub.dto.request.DatiPagamentoDto;
import it.unicam.hackhub.dto.request.NuovoTeamDto;
import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;
import it.unicam.hackhub.model.pagamento.DatiPagamento;
import it.unicam.hackhub.model.pagamento.MetodoPagamento;
import it.unicam.hackhub.repository.TeamRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

/**
 * Servizio applicativo responsabile della gestione dei {@link Team} sulla piattaforma.
 * Consente la creazione di nuovi gruppi, l'uscita di un componente dal proprio team
 * e la configurazione dei {@link DatiPagamento} per la riscossione dei premi.
 */
@Service
@Transactional
public class TeamService {
    private final TeamRepository teamRepository;

    /**
     * Costruisce una nuova istanza di {@code TeamService} inizializzando il repository necessario.
     *
     * @param teamRepository il repository per la persistenza dei team (non può essere {@code null})
     * @throws NullPointerException se {@code teamRepository} è {@code null}
     */
    public TeamService(TeamRepository teamRepository) {
        this.teamRepository = Objects.requireNonNull(teamRepository);
    }

    /**
     * Crea e salva un nuovo team con il nome specificato, impostando l'utente richiedente
     * come fondatore e primo componente.
     *
     * @param nuovoTeamDto il {@link NuovoTeamDto} contenente il nome scelto per il team
     * @param richiedente  l'{@link Utente} che fonda il team
     * @return l'istanza di {@link Team} creata e persistita
     * @throws IllegalStateException se esiste già un team con lo stesso nome
     *                               o se l'utente fa già parte di un altro team
     */
    public Team creaTeam(NuovoTeamDto nuovoTeamDto, Utente richiedente){
        if (teamRepository.findByNome(nuovoTeamDto.nome()).isPresent())
            throw new OperazioneNonConsentitaException("Team già esistente");
        return teamRepository.save(new Team(nuovoTeamDto.nome(), richiedente));
    }

    /**
     * Rimuove l'utente dal team a cui attualmente appartiene.
     *
     * @param utente l'{@link Utente} che intende abbandonare il proprio team
     * @throws IllegalStateException se l'utente non fa parte di alcun team
     *                               o se il team è attualmente impegnato in un hackathon
     */
    public void abbandonaTeam(Utente utente) {
        if (!utente.hasTeam())
            throw new OperazioneNonConsentitaException("L'utente non appartiene ad alcun team.");
        utente.getTeam().eliminaUtente(utente);
    }

    /**
     * Configura o aggiorna i dati di pagamento del team a cui appartiene l'utente richiedente.
     *
     * @param membro l'{@link Utente} componente del team che effettua l'operazione
     * @param dati   il {@link DatiPagamentoDto} contenente il metodo di pagamento e la coordinata
     * @throws IllegalArgumentException se il metodo di pagamento non è valido o la coordinata non rispetta il formato richiesto
     * @throws AccessoNegatoException   se l'utente non appartiene al team
     * @throws IllegalStateException    se l'utente non fa parte di alcun team
     */
    public void impostaDatiPagamento(Utente membro, DatiPagamentoDto dati){
        MetodoPagamento metodo = MetodoPagamento.valueOf(dati.metodoPagamento().toUpperCase());
        membro.getTeam().impostaDatiPagamento(membro, new DatiPagamento(metodo, dati.coordinata()));
    }

}

