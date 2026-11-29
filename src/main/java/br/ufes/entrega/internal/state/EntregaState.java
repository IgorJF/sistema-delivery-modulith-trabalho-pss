package br.ufes.entrega.internal.state;

import br.ufes.entrega.internal.model.Entrega;

public abstract class EntregaState {

    protected Entrega entrega;

    public EntregaState(Entrega entrega) {
        this.entrega = entrega;
    }

    public void despachar() {
        throw new RuntimeException("Não é possível despachar uma entrega no estado: " + getNome());
    }

    public void concluir() {
        throw new RuntimeException("Não é possível concluir uma entrega no estado: " + getNome());
    }

    public abstract String getNome();
}