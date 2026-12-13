package it.unicam.hackhub.model.pagamento;

import java.util.regex.Pattern;

public enum MetodoPagamento {
    PAYPAL("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"),
    BONIFICO("^[A-Z]{2}\\d{2}[A-Z0-9]{11,30}$");

    private final Pattern formato;

    MetodoPagamento(String regex){this.formato = Pattern.compile(regex);}

    public boolean coordinataValida(String coordinata){
        return formato.matcher(coordinata).matches();
    }
}
