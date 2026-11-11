package it.unicam.hackhub.service;

public class PagamentoService implements IPagamentoService {
    //TODO Da aggiustare in base alla struttura di un service
    /*private double importoVincita;
    private String metodoPagamento, coordinata;

    //private final pagamentoRepository pagamentoRepository;

    public PagamentoService(double importoVincita, String metodoPagamento, String coordinata) {
        this.importoVincita = importoVincita;
        this.metodoPagamento = metodoPagamento;
        this.coordinata = coordinata;
    }

    //public boolean verificaVincita() {return false;}

    public void eseguiPagamento() throws Exception {
        verificaMetodo();
        verificaCoordinata();

        //sto pensando a cosa scrivere

    }

    private void verificaMetodo() {
        if(!metodoPagamento.matches("PayPal|Bonifico Bancario"))
            throw new IllegalArgumentException(metodoPagamento + " non è un metodo di pagamento supportato. Utilizzare PayPal o Bonifico Bancario.");
    }

    private void verificaCoordinata() {
        if((metodoPagamento.equals("PayPal") && !coordinata.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"))
           || (metodoPagamento.equals("Bonifico Bancario") && !coordinata.matches("^[A-Z]{2}\\d{2}[A-Z0-9]{11,30}$")))
            throw new IllegalArgumentException(coordinata + " non è una coordinata valida per " + metodoPagamento);
    }


    public double getImportoVincita() {return importoVincita;}
    public void setImportoVincita(double importoVincita) {this.importoVincita = importoVincita;}

    public String getMetodoPagamento() {return metodoPagamento;}
    public void setMetodoPagamento(String metodoPagamento) {this.metodoPagamento = metodoPagamento;}

    public String getCoordinata() {return coordinata;}
    public void setCoordinata(String coordinata) {this.coordinata = coordinata;}*/
}
