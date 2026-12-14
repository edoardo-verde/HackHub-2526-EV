package it.unicam.hackhub.service;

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

@Service
@Transactional
public class PagamentoService {
    private final PagamentoRepository pagamentoRepository;
    private final SistemaPagamento sistemaPagamento;
    private final Clock clock;

    public PagamentoService(PagamentoRepository pagamentoRepository, SistemaPagamento sistemaPagamento, Clock clock) {
        this.pagamentoRepository = Objects.requireNonNull(pagamentoRepository);
        this.sistemaPagamento = Objects.requireNonNull(sistemaPagamento);
        this.clock = Objects.requireNonNull(clock);
    }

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
            throw new IllegalStateException("Il premio di questo hackathon è già stato erogato.");
    }
}
