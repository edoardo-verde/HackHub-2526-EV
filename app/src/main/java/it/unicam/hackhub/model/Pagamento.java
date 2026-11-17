package it.unicam.hackhub.model;

public class Pagamento extends Entita {

    private Team teamVincitore;
    private double importoVincita;
    private String metodoPagamento, coordinata;

    public Pagamento(Team teamVincitore, double importoVincita, String metodoPagamento, String coordinata) {
        this.teamVincitore = teamVincitore;
        this.importoVincita = importoVincita;
        this.metodoPagamento = metodoPagamento;
        this.coordinata = coordinata;
    }

    public void verificaDatiPagamento() {
        if(!metodoPagamento.matches("PayPal|Bonifico Bancario"))
            throw new IllegalArgumentException(metodoPagamento + " non è un metodo di pagamento supportato. Utilizzare PayPal o Bonifico Bancario.");

        if((metodoPagamento.equals("PayPal") && !coordinata.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$"))
           ||
           (metodoPagamento.equals("Bonifico Bancario") && !coordinata.matches("^[A-Z]{2}\\d{2}[A-Z0-9]{11,30}$")) )
            throw new IllegalArgumentException(coordinata + " non è una coordinata valida per " + metodoPagamento);
    }

    public Team getTeamVincitore() {return teamVincitore;}
    public void setTeamVincitore(Team teamVincitore) {this.teamVincitore = teamVincitore;}

    public double getImportoVincita() {return importoVincita;}
    public void setImportoVincita(double importoVincita) {this.importoVincita = importoVincita;}

    public String getMetodoPagamento() {return metodoPagamento;}
    public void setMetodoPagamento(String metodoPagamento) {this.metodoPagamento = metodoPagamento;}

    public String getCoordinata() {return coordinata;}
    public void setCoordinata(String coordinata) {this.coordinata = coordinata;}
}



/*package it.unicam.hackhub.model;

public class Saldo {
    //TODO ipotetica classe per destinazione del denaro di Pagamento, potrei cancellare, ci sto ragionando
    private String coordinata;
    private String metodoPagamento;
    private Team teamPagato;
    private double importoSaldo;


    public Saldo(String coordinata, Team teamPagato, double importoSaldo) {
        this.coordinata = coordinata;
        this.teamPagato = teamPagato;
        this.importoSaldo = importoSaldo;
    }
}*/
