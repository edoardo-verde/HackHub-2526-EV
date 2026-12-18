package it.unicam.hackhub.model.hackathon;

import it.unicam.hackhub.model.Utente;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

/**
 * Builder per la costruzione e validazione di un'istanza di {@link Hackathon}.
 * Consente di configurare in modo fluente tutti i parametri dell'evento
 * e verifica il rispetto dei vincoli di dominio prima della creazione dell'oggetto.
 */
public class HackathonBuilder {
    private String nome, luogo;
    private LocalDate inizioIscrizioni, scadenzaIscrizioni, dataInizio, dataFine;
    private BigDecimal premioInDenaro;
    private int dimensioneMaxTeam;
    private Utente giudice, organizzatore;
    private Set<Utente> mentori;
    private String regolamento;

    /**
     * Inizializza un nuovo builder con un insieme vuoto di mentori.
     */
    public HackathonBuilder(){
        this.mentori = new HashSet<>();
    }

    /**
     * Imposta il nome dell'hackathon.
     *
     * @param nome il nome identificativo dell'evento
     * @return l'istanza corrente del builder
     */
    public HackathonBuilder setNome(String nome){
        this.nome = nome;
        return this;
    }

    /**
     * Imposta il luogo in cui si svolgerà l'hackathon.
     *
     * @param luogo il luogo dell'evento
     * @return l'istanza corrente del builder
     */
    public HackathonBuilder setLuogo(String luogo){
        this.luogo = luogo;
        return this;
    }

    /**
     * Imposta la data di apertura delle iscrizioni.
     *
     * @param inizioIscrizioni la data di inizio iscrizioni
     * @return l'istanza corrente del builder
     */
    public HackathonBuilder setInizioIscrizioni(LocalDate inizioIscrizioni){
        this.inizioIscrizioni = inizioIscrizioni;
        return this;
    }

    /**
     * Imposta la data di chiusura delle iscrizioni.
     *
     * @param scadenzaIscrizioni la data limite per iscrivere un team
     * @return l'istanza corrente del builder
     */
    public HackathonBuilder setScadenzaIscrizioni(LocalDate scadenzaIscrizioni){
        this.scadenzaIscrizioni = scadenzaIscrizioni;
        return this;
    }

    /**
     * Imposta la data di inizio della competizione.
     *
     * @param dataInizio la data di avvio dell'hackathon
     * @return l'istanza corrente del builder
     */
    public HackathonBuilder setDataInizio(LocalDate dataInizio){
        this.dataInizio = dataInizio;
        return this;
    }

    /**
     * Imposta la data di conclusione della competizione.
     *
     * @param dataFine la data di fine dell'hackathon
     * @return l'istanza corrente del builder
     */
    public HackathonBuilder setDataFine(LocalDate dataFine){
        this.dataFine = dataFine;
        return this;
    }

    /**
     * Imposta l'importo del premio in denaro per il team vincitore.
     *
     * @param premioInDenaro il valore del premio (maggiore di zero, massimo 2 cifre decimali)
     * @return l'istanza corrente del builder
     */
    public HackathonBuilder setPremioInDenaro(BigDecimal premioInDenaro){
        this.premioInDenaro = premioInDenaro;
        return this;
    }

    /**
     * Imposta il numero massimo di componenti consentiti per ciascun team.
     *
     * @param dimensioneMaxTeam la dimensione massima di un team (maggiore di zero)
     * @return l'istanza corrente del builder
     */
    public HackathonBuilder setDimensioneMaxTeam(int dimensioneMaxTeam){
        this.dimensioneMaxTeam = dimensioneMaxTeam;
        return this;
    }

    /**
     * Imposta il giudice dell'hackathon.
     *
     * @param giudice l'utente designato come giudice
     * @return l'istanza corrente del builder
     */
    public HackathonBuilder setGiudice(Utente giudice){
        this.giudice = giudice;
        return this;
    }

    /**
     * Imposta l'organizzatore dell'hackathon.
     *
     * @param organizzatore l'utente responsabile dell'organizzazione
     * @return l'istanza corrente del builder
     */
    public HackathonBuilder setOrganizzatore(Utente organizzatore){
        this.organizzatore = organizzatore;
        return this;
    }

    /**
     * Aggiunge un mentore all'insieme dei mentori dell'hackathon.
     *
     * @param mentore l'utente da aggiungere come mentore
     * @return l'istanza corrente del builder
     */
    public HackathonBuilder addMentore(Utente mentore){
        this.mentori.add(mentore);
        return this;
    }

    /**
     * Imposta il regolamento dell'hackathon.
     *
     * @param regolamento il regolamento da impostare
     * @return l'istanza corrente del builder
     */
    public HackathonBuilder setRegolamento(String regolamento){
        this.regolamento = regolamento;
        return this;
    }

    /**
     * Valida i parametri configurati e crea una nuova istanza di {@link Hackathon}.
     *
     * @return una nuova istanza valida di {@link Hackathon}
     * @throws IllegalArgumentException se uno o più campi obbligatori mancano o violano i vincoli
     *                                  (es. date incoerenti, premio non valido, dimensione team non positiva,
     *                                  assenza di mentori o coincidenza tra giudice e mentore)
     */
    public Hackathon build() {
        valida();
        return new Hackathon(
                nome, luogo, inizioIscrizioni, scadenzaIscrizioni, dataInizio, dataFine, premioInDenaro,
                dimensioneMaxTeam, giudice, organizzatore, mentori, regolamento);
    }

    private void valida() {
        richiedi(nome == null || nome.isBlank(), "Nome obbligatorio.");
        richiedi(luogo == null || luogo.isBlank(), "Luogo obbligatorio.");
        richiedi(inizioIscrizioni == null || scadenzaIscrizioni == null || dataInizio == null ||
                dataFine == null, "Date obbligatorie.");
        richiedi(inizioIscrizioni.isAfter(scadenzaIscrizioni) || scadenzaIscrizioni.isAfter(dataInizio),
                "La data di inizio delle iscrizioni deve essere precedente alla data di scadenza.");
        richiedi(dataInizio.isAfter(dataFine), "La data di inizio deve essere precedente alla data di fine.");
        richiedi(premioInDenaro == null || premioInDenaro.signum() <= 0,
                "Il valore del premio deve essere maggiore di 0.");
        richiedi(premioInDenaro.scale() > 2,
                "Il premio può avere al massimo due cifre decimali.");
        richiedi(dimensioneMaxTeam <= 0, "La dimensione del team deve essere maggiore di 0.");
        richiedi(giudice == null, "Giudice obbligatorio.");
        richiedi(organizzatore == null, "Organizzatore obbligatorio.");
        richiedi(mentori.contains(giudice), "Il giudice non può essere un mentore.");
        richiedi(mentori.isEmpty(), "Obbligatorio assegnare almeno un mentore.");
        richiedi(regolamento == null || regolamento.isBlank(), "Regolamento obbligatorio.");
    }

    private void richiedi(boolean condizione, String messaggio) {
        if(condizione){
            throw new IllegalArgumentException(messaggio);
        }
    }

}
