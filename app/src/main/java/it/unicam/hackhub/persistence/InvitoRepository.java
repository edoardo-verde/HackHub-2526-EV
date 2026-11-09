package it.unicam.hackhub.persistence;

import it.unicam.hackhub.model.Invito;

import java.util.List;

public class InvitoRepository {

        private List<Invito> inviti;

        public InvitoRepository(List<Invito> inviti){
            this.inviti = inviti;
        }

        public void aggiungiInvito(Invito invito){
            inviti.add(invito);
        }

        public List<Invito> getInviti(){
            return inviti;
        }

    //TODO Metodo per caricare lista da database
}

