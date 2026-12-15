package it.unicam.hackhub.dto.response;

import it.unicam.hackhub.model.pagamento.Pagamento;

import java.math.BigDecimal;

public record PagamentoDto(Long id, String team, BigDecimal importo, String stato,
                           String idTransazione, String motivoFallimento) {
    public static PagamentoDto da(Pagamento p) {
        return new PagamentoDto(p.getId(), p.getTeamVincitore().getNome(), p.getImportoVincita(),
                p.getStato().name(), p.getIdTransazione(), p.getMotivoFallimento());
    }
}
