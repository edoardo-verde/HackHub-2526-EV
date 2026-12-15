package it.unicam.hackhub.model.pagamento;

import java.util.regex.Pattern;

/**
 * Enumerazione dei metodi di pagamento supportati dal sistema.
 * Ciascun metodo definisce un'espressione regolare per validare il formato
 * della coordinata associata.
 */
public enum MetodoPagamento {
    /**
     * Pagamento tramite circuito PayPal; richiede un indirizzo email valido come coordinata.
     */
    PAYPAL("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"),

    /**
     * Pagamento tramite bonifico bancario; richiede un codice IBAN valido come coordinata.
     */
    BONIFICO("^[A-Z]{2}\\d{2}[A-Z0-9]{11,30}$");

    private final Pattern formato;

    MetodoPagamento(String regex){this.formato = Pattern.compile(regex);}

    /**
     * Verifica se la coordinata fornita rispetta il formato richiesto dal metodo di pagamento.
     *
     * @param coordinata la stringa da validare (es. indirizzo email o codice IBAN)
     * @return {@code true} se la coordinata corrisponde al formato previsto, {@code false} altrimenti
     */
    public boolean coordinataValida(String coordinata){
        return formato.matcher(coordinata).matches();
    }
}

