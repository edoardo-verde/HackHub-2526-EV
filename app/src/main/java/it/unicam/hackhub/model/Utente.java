package it.unicam.hackhub.model;

import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

public class Utente {
    Scanner scanner = new Scanner(System.in);
    private long id;
    private String nomeCognome, username, email, password, nomeTeamCreato, nomeUtente;
    List<Utente> nomeUtentiAggiuntiAlTeam = new ArrayList<>();
    private Team team;

    public Utente(String nomeCognome, String username, String email, String password) {
        //TODO metodo per generare id
        this.nomeCognome = nomeCognome;
        this.username = username;
        this.email = email;
        this.password = password;
    }

    public Utente(String nomeCognome, String username, String email, String password, Team team) {
        this.nomeCognome = nomeCognome;
        this.username = username;
        this.email = email;
        this.password = password;
        this.team = team;
    }

    public long getId() {return this.id;}

    public String getNomeCognome() {return nomeCognome;}
    public void setNomeCognome(String nomeCognome) {this.nomeCognome = nomeCognome;}

    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}

    public Team getTeam() {return team;}
    public void setTeam(Team team) {this.team = team;}
    public boolean hasTeam(){
        return team!=null;
    }

    public void createTeam(Hackathon hackathon)
    {
        if (hasTeam()) {
            throw new IllegalStateException("L'utente ha già un team e non può crearne un altro");
        } else
        {
            System.out.println("Team generato. Per favore inserire il nome del team e il nome dei partecipanti \n");
            System.out.println("Nome team: ");
            String nomeTeamCreato = scanner.nextLine();
            Utente utente = new Utente(
                    nomeCognome,
                    "",
                    "",
                    ""
            );
            nomeUtentiAggiuntiAlTeam.add(utente);
            for( int i = 1; i < hackathon.dimensioneMaxTeam; i++)
            {
                System.out.println("Nome utente " +i+ ": ");
                nomeUtente = scanner.nextLine();
                Utente utenteNuovo = new Utente( //TODO rimpiazzare questo oggetto con un oggetto ricavato dalla ricerca dell'utente dal database
                        nomeUtente,
                        "",
                        "",
                        ""
                );
                nomeUtentiAggiuntiAlTeam.add(utenteNuovo);
            }
            this.team = new Team(nomeTeamCreato, nomeUtentiAggiuntiAlTeam);
        }
    }
}
