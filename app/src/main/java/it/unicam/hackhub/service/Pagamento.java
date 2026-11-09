package it.unicam.hackhub.service;

public class Pagamento implements SistemaPagamento {

    private double importoVincita;
    private String metodoPagamento, coordinata;

    public Pagamento(double importoVincita, String metodoPagamento, String coordinata) {
        this.importoVincita = importoVincita;
        this.metodoPagamento = metodoPagamento;
        this.coordinata = coordinata;
    }

    //public boolean verificaVincita() {return false;}

    public void eseguiPagamento() throws Exception {
        verificaMetodo();
        verificaCoordinata();


    }

    private void verificaMetodo() throws Exception {
        if(!metodoPagamento.equals("PayPal") || !metodoPagamento.equals("Bonifico Bancario"))
            throw new Exception(metodoPagamento + " non è un metodo di pagamento supportato. Utilizzare PayPal o Bonifico Bancario.");
    }

    private void verificaCoordinata() throws Exception {
        if((metodoPagamento.equals("PayPal") && !coordinata.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"))
           || (metodoPagamento.equals("Bonifico Bancario") && !coordinata.matches("^[A-Z]{2}\\d{2}[A-Z0-9]{11,30}$")))
            throw new Exception(coordinata + " non è una coordinata valida per " + metodoPagamento);
    }


    public double getImportoVincita() {return importoVincita;}
    public void setImportoVincita(double importoVincita) {this.importoVincita = importoVincita;}

    public String getMetodoPagamento() {return metodoPagamento;}
    public void setMetodoPagamento(String metodoPagamento) {this.metodoPagamento = metodoPagamento;}

    public String getCoordinata() {return coordinata;}
    public void setCoordinata(String coordinata) {this.coordinata = coordinata;}
}
