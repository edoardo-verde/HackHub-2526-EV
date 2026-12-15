package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.Utente;

import java.util.List;

/**
 * DTO di risposta che espone i dettagli principali di un {@link Team},
 * includendo l'elenco dei componenti, lo stato di impegno in un hackathon
 * e la presenza dei dati di pagamento.
 *
 * @param id                      l'identificativo univoco del team
 * @param nome                    il nome univoco del team
 * @param componenti              la lista degli username degli utenti che compongono il team
 * @param impegnato               {@code true} se il team sta attualmente partecipando a un hackathon, {@code false} altrimenti
 * @param datiPagamentoImpostati  {@code true} se il team ha già configurato i dati di pagamento, {@code false} altrimenti
 */
public record TeamDto(Long id, String nome, List<String> componenti, boolean impegnato, boolean datiPagamentoImpostati){

    /**
     * Crea una nuova istanza di {@link TeamDto} a partire dall'entità di dominio {@link Team}.
     *
     * @param t l'entità {@link Team} da convertire
     * @return il DTO popolato con i dati del team
     */
    public static TeamDto da(Team t){
        return new TeamDto(t.getId(), t.getNome(),
                t.getComponenti().stream().map(Utente::getUsername).toList(),
                t.teamImpegnato(), t.getDatiPagamento().isPresent());
    }
}
