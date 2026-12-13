package it.unicam.hackhub.model.pagamento;

import it.unicam.hackhub.dto.DatiPagamentoDto;

public record DatiPagamento(MetodoPagamento metodo, String coordinata){
    public DatiPagamento{
        if(metodo == null)
            throw new IllegalArgumentException("Metodo di pagamento obbligatorio.");
        if(coordinata == null || !metodo.coordinataValida(coordinata))
            throw new IllegalArgumentException(coordinata + "non è una coordinata valida per" + metodo);
    }
}
