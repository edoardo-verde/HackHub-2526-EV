package it.unicam.hackhub.model.pagamento;

import it.unicam.hackhub.model.Entita;
import it.unicam.hackhub.model.Team;
import it.unicam.hackhub.model.hackathon.Hackathon;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Pagamento extends Entita {

    @ManyToOne(optional = false)
    @JoinColumn(name = "hackathon_id")
    private Hackathon hackathon;

    @ManyToOne(optional = false)
    @JoinColumn(name = "team_vincitore")
    private Team teamVincitore;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal importoVincita;

    @Column(nullable = false)
    private LocalDateTime data;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatoPagamento stato;

    private String idTransazione;

    @Column(length = 500)
    private String motivoFallimento;

    protected Pagamento(){}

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
