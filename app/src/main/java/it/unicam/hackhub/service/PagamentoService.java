package it.unicam.hackhub.service;

import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import it.unicam.hackhub.exceptions.PagamentoFallitoException;
import it.unicam.hackhub.integration.pagamento.SistemaPagamento;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.pagamento.DatiPagamento;
import it.unicam.hackhub.model.pagamento.Pagamento;
import it.unicam.hackhub.repository.PagamentoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

/**
 * Servizio applicativo responsabile dell'erogazione e della tracciatura dei {@link Pagamento}
 * relativi ai premi in denaro destinati ai team vincitori degli {@link Hackathon}.
 * Coordina la verifica dei dati di pagamento del beneficiario, l'invocazione del servizio
 * esterno {@link SistemaPagamento} e il salvataggio dell'esito nel repository.
 */
@Service
@Transactional
public class PagamentoService {
    private final PagamentoRepository pagamentoRepository;
    private final SistemaPagamento sistemaPagamento;
    private final Clock clock;

    /**
     * Costruisce una nuova istanza di {@code PagamentoService} inizializzando le dipendenze necessarie.
     *
     * @param pagamentoRepository il repository per la persistenza dei pagamenti (non può essere {@code null})
     * @param sistemaPagamento    l'interfaccia verso il servizio esterno di pagamento (non può essere {@code null})
     * @param clock               l'orologio di sistema utilizzato per registrare il timestamp dell'operazione (non può essere {@code null})
     * @throws NullPointerException se uno dei parametri è {@code null}
     */
    public PagamentoService(PagamentoRepository pagamentoRepository, SistemaPagamento sistemaPagamento, Clock clock) {
        this.pagamentoRepository = Objects.requireNonNull(pagamentoRepository);
        this.sistemaPagamento = Objects.requireNonNull(sistemaPagamento);
        this.clock = Objects.requireNonNull(clock);
    }

    /**
     * Predispone ed esegue l'erogazione del premio in denaro al team vincitore dell'hackathon.
     * Se il team non ha configurato i {@link DatiPagamento} o se il circuito esterno rifiuta
     * la transazione, il pagamento viene comunque salvato in stato fallito con il relativo motivo.
     *
     * @param hackathon l'{@link Hackathon} concluso di cui liquidare il premio
     * @return l'entità {@link Pagamento} persistita con l'esito dell'operazione (erogato o fallito)
     * @throws IllegalStateException se il premio per questo hackathon risulta già erogato
     *                               o se non è stato ancora proclamato un team vincitore
     */
    public Pagamento erogaPremio(Hackathon hackathon) {
        verificaPagamentoErogato(hackathon);

        Pagamento pagamento = new Pagamento(hackathon, LocalDateTime.now(clock));
        Optional<DatiPagamento> dati = pagamento.getTeamVincitore().getDatiPagamento();

        if (dati.isEmpty()) {
            pagamento.segnaFallito("Il team non ha impostato i dati di pagamento.");
        } else {
            try {
                String id = sistemaPagamento.eroga(dati.get(), pagamento.getImportoVincita(),
                        "Premio hackathon " + hackathon.getNome());
                pagamento.segnaErogato(id);
            } catch (PagamentoFallitoException e) {
                pagamento.segnaFallito(e.getMessage());
            }
        }
        pagamentoRepository.save(pagamento);
        return pagamento;
    }

    private void verificaPagamentoErogato(Hackathon hackathon){
        if(pagamentoRepository.findByHackathon(hackathon).stream().anyMatch(Pagamento::isErogato))
            throw new OperazioneNonConsentitaException("Il premio di questo hackathon è già stato erogato.");
    }
}

