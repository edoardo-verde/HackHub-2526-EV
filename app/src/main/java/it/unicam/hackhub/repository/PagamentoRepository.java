package it.unicam.hackhub.repository;

import it.unicam.hackhub.model.Pagamento;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class PagamentoRepository extends Repository<Pagamento> {

    public PagamentoRepository() {
        super();
    }

    public PagamentoRepository(Set<Pagamento> pagamenti) {
        super(pagamenti);
    }

    public void save() {}
}
