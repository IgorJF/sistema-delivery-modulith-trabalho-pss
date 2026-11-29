package br.ufes.entrega.internal.state;

import br.ufes.entrega.internal.model.Entrega;

public class EntregueState extends EntregaState {

    public EntregueState(Entrega entrega) {
        super(entrega);
    }

    @Override
    public String getNome() {
        return "Entregue";
    }
}