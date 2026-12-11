package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.RichiestaSupporto;
import it.unicam.hackhub.model.hackathon.Hackathon;

import java.util.Set;

public class RichiestaSupportoRepository extends Repository<RichiestaSupporto> {

    public Set<RichiestaSupporto> getByHackathon(Hackathon hackathon){
        return getStreamToSet(r -> r.getHackathon().equals(hackathon));
    }

    @Override
    public void save() {

    }
}
