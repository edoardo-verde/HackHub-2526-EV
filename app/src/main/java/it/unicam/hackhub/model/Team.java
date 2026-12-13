package it.unicam.hackhub.model;

import it.unicam.hackhub.exceptions.AccessoNegatoException;
import it.unicam.hackhub.model.hackathon.Hackathon;
import it.unicam.hackhub.model.pagamento.DatiPagamento;

import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

public class Team extends Entita{
    private String nome;
    private Set<Utente> componenti;
    private Hackathon hackatonInCorso;
    private DatiPagamento datiPagamento;

    public Team(String nome, Utente fondatore){
        this.nome = nome;
        componenti = new HashSet<>();
        aggiungiUtente(fondatore);
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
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
