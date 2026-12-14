package it.unicam.hackhub.model.pagamento;

import it.unicam.hackhub.model.Entita;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.hackathon.Hackathon;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Pagamento extends Entita {

    private final Hackathon hackathon;
    private final Team teamVincitore;
    private final BigDecimal importoVincita;
    private final LocalDateTime data;
    private StatoPagamento stato;
    private String idTransazione;
    private String motivoFallimento;

    public Pagamento(Hackathon hackathon, LocalDateTime data) {
        Team vincitore = hackathon.getTeamVincitore();
        if (vincitore == null)
            throw new IllegalStateException("Nessun vincitore proclamato per questo hackathon.");
        this.hackathon = hackathon;
        this.teamVincitore = vincitore;
        this.importoVincita = hackathon.getPremioInDenaro();
        this.stato = StatoPagamento.DA_EROGARE;
        this.data = data;
    }

    public void segnaErogato(String idTransazione) {
        verificaDaErogare();
        this.idTransazione = idTransazione;
        this.stato = StatoPagamento.EROGATO;
    }

    public void segnaFallito(String motivo) {
        verificaDaErogare();
        this.motivoFallimento = motivo;
        this.stato = StatoPagamento.FALLITO;
    }

    public boolean isErogato() { return stato == StatoPagamento.EROGATO; }

    private void verificaDaErogare() {
        if (stato != StatoPagamento.DA_EROGARE)
            throw new IllegalStateException("Pagamento già concluso.");
    }

    public Team getTeamVincitore() {return teamVincitore;}
    public BigDecimal getImportoVincita() {return importoVincita;}
    public Hackathon getHackathon() {return hackathon;}
    public LocalDateTime getData() {return data;}
    public StatoPagamento getStato() {return stato;}
    public String getIdTransazione() {return idTransazione;}
    public String getMotivoFallimento() {return motivoFallimento;}
}
