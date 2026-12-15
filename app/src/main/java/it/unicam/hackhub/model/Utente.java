package it.unicam.hackhub.model;

import it.unicam.hackhub.exceptions.OperazioneNonConsentitaException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

/**
 * Rappresenta un utente registrato sulla piattaforma HackHub.
 * Memorizza i dati anagrafici, le credenziali di accesso e l'eventuale
 * appartenenza a un {@link Team}.
 */
@Entity
public class Utente extends Entita{

    @Column(nullable = false)
    private String nomeCognome;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @ManyToOne
    @JoinColumn(name = "team_id")
    private Team team;

    /**
     * Costruttore protetto senza argomenti richiesto da JPA.
     */
    protected Utente(){}

    /**
     * Crea un nuovo utente con i dati anagrafici e le credenziali specificate.
     *
     * @param nomeCognome il nome e cognome dell'utente
     * @param username    lo username univoco scelto dall'utente
     * @param email       l'indirizzo email univoco dell'utente
     * @param password    la password dell'account
     */
    public Utente(String nomeCognome, String username, String email, String password) {
        this.nomeCognome = nomeCognome;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    /**
     * Restituisce il nome e cognome dell'utente.
     *
     * @return il nome completo dell'utente
     */
    public String getNomeCognome() {return nomeCognome;}

    /**
     * Restituisce lo username dell'utente.
     *
     * @return lo username univoco
     */
    public String getUsername() {return username;}

    /**
     * Restituisce l'indirizzo email dell'utente.
     *
     * @return l'email dell'utente
     */
    public String getEmail() {return email;}

    /**
     * Restituisce la password dell'utente.
     *
     * @return la password memorizzata
     */
    public String getPassword() {return password;}

    /**
     * Aggiorna la password dell'utente previa verifica della password attuale
     * e della validità della nuova password.
     *
     * @param vecchia la password attualmente in uso
     * @param nuova   la nuova password da impostare
     * @throws IllegalArgumentException se la password attuale non corrisponde, se la nuova è {@code null} o vuota,
     *                                  oppure se coincide con quella attuale
     */
    public void cambiaPassword(String vecchia, String nuova) {
        if (!password.equals(vecchia))
            throw new IllegalArgumentException("Password attuale errata.");
        if (nuova == null || nuova.isBlank())
            throw new IllegalArgumentException("La nuova password non può essere vuota.");
        if (nuova.equals(vecchia))
            throw new IllegalArgumentException("La nuova password deve essere diversa da quella attuale.");
        this.password = nuova;
    }

    /**
     * Verifica se la password fornita corrisponde a quella dell'utente.
     *
     * @param password la password da verificare
     * @return {@code true} se la password corrisponde, {@code false} altrimenti
     */
    public boolean verificaPassword(String password){
        return this.password.equals(password);
    }

    /**
     * Restituisce il team a cui appartiene l'utente.
     *
     * @return il {@link Team} dell'utente
     * @throws IllegalStateException se l'utente non fa parte di alcun team
     */
    public Team getTeam() {
        if(team == null)
            throw new OperazioneNonConsentitaException("L'utente non fa parte di alcun team.");
        return team;
    }

    /**
     * Associa l'utente a un team oppure ne rimuove l'appartenenza.
     *
     * @param team il {@link Team} da associare, oppure {@code null} per rimuovere l'utente dal team
     */
    public void setTeam(Team team) {this.team = team;}

    /**
     * Verifica se l'utente è attualmente membro di un team.
     *
     * @return {@code true} se l'utente appartiene a un team, {@code false} altrimenti
     */
    public boolean hasTeam(){
        return team!=null;
    }
}
