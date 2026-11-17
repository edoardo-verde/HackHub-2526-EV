package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Hackathon;
import it.unicam.hackhub.model.Sottomissione;
import it.unicam.hackhub.model.Team;

import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class SottomissioneRepository extends Repository<Sottomissione>{
    public SottomissioneRepository() {super();}

    public SottomissioneRepository(Set<Sottomissione> sottomissioni) {super(sottomissioni);}

    public void save(){
        //TODO metodo per salvare repo in DB
    }

    public Set<Sottomissione> getByTeam(Team team){
        return getAll().stream().filter(s->s.getTeam().equals(team)).collect(Collectors.toSet());
    }

    public Set<Sottomissione> getByHackathon(Hackathon hackathon){
        return getAll().stream().filter(s->s.getHackathon().equals(hackathon)).collect(Collectors.toSet());
    }

    public Sottomissione getByHackathonAndTeam(Hackathon hackathon, Team team) throws Exception {
        return getByHackathon(hackathon).stream()
                .filter(s->s.getTeam().equals(team)).findFirst()
                .orElseThrow(() -> new Exception("Hackathon o Team non trovato"));
    }




}
