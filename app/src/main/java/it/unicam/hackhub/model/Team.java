package it.unicam.hackhub.model;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.pagamento.DatiPagamento;
import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

@Entity
public class Team extends Entita{

    @Column(nullable = false, unique = true)
    private String nome;

    @OneToMany(mappedBy = "team")
    private Set<Utente> componenti = new HashSet<>();

    @ManyToOne
    @JoinColumn(name = "hackathon_in_corso_id")
    private Hackathon hackatonInCorso;

    @Embedded
    private DatiPagamento datiPagamento;

    protected Team(){}

    public Team(String nome, Utente fondatore){
        this.nome = nome;
        aggiungiUtente(fondatore);
    }

    public String getNome() {
        return this.nome;
    }

    public Set<Utente> getComponenti(){
        return this.componenti;
    }

    public void aggiungiUtente(Utente utente){
        if(teamImpegnato())
            throw new IllegalStateException("Impossibile modificare il team se è impegnato in un hackathon");
        if(utente.hasTeam())
            throw new IllegalStateException("L'utente appartiene già a un altro team.");

        componenti.add(utente);
        utente.setTeam(this);
    }

    public void eliminaUtente(Utente utente){
        if(teamImpegnato())
            throw new IllegalStateException("Impossibile modificare il team se è impegnato in un hackathon");
        if(!componenti.remove(utente))
            throw new IllegalArgumentException("Utente non presente nel team.");
        utente.setTeam(null);
    }

    public Hackathon getHackatonInCorso(){
        if(hackatonInCorso == null)
            throw new IllegalStateException("Il team non sta partecipando ad alcun hackathon.");
        return this.hackatonInCorso;
    }

    public void setHackatonInCorso(Hackathon hackathon){this.hackatonInCorso = hackathon;}

    public boolean teamImpegnato(){
        return hackatonInCorso != null;
    }

    public void impostaDatiPagamento(Utente richiedente, DatiPagamento dati){
        if(!componenti.contains(richiedente))
            throw new AccessoNegatoException("Solo un componente del team può impostare i dati di pagamento");
        this.datiPagamento = Objects.requireNonNull(dati);
    }

    public Optional<DatiPagamento> getDatiPagamento(){
        return Optional.ofNullable(datiPagamento);
    }

}
