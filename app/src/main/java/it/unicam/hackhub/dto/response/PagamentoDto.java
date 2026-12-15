package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.pagamento.Pagamento;

import java.math.BigDecimal;

/**
 * DTO di risposta che espone i dettagli di un {@link Pagamento} relativo
 * al premio in denaro spettante al team vincitore di un hackathon.
 *
 * @param id               l'identificativo univoco del pagamento
 * @param team             il nome del team vincitore beneficiario
 * @param importo          l'importo del premio da erogare o erogato
 * @param stato            lo stato corrente del pagamento (es. {@code DA_EROGARE}, {@code EROGATO}, {@code FALLITO})
 * @param idTransazione    l'identificativo della transazione esterna, oppure {@code null} se non erogato
 * @param motivoFallimento la motivazione del fallimento dell'erogazione, oppure {@code null} se non fallito
 */
public record PagamentoDto(Long id, String team, BigDecimal importo, String stato,
                           String idTransazione, String motivoFallimento) {

    /**
     * Crea una nuova istanza di {@link PagamentoDto} a partire dall'entità di dominio {@link Pagamento}.
     *
     * @param p l'entità {@link Pagamento} da convertire
     * @return il DTO popolato con i dati del pagamento
     */
    public static PagamentoDto da(Pagamento p) {
        return new PagamentoDto(p.getId(), p.getTeamVincitore().getNome(), p.getImportoVincita(),
                p.getStato().name(), p.getIdTransazione(), p.getMotivoFallimento());
    }
}

