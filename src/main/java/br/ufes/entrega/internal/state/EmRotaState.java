package br.ufes.entrega.internal.state;

import br.ufes.entrega.internal.model.Entrega;
import java.time.LocalDateTime;

public class EmRotaState extends EntregaState {

    public EmRotaState(Entrega entrega) {
        super(entrega);
    }

    @Override
    public void concluir() {
        entrega.setDataEntrega(LocalDateTime.now());
        entrega.setEstado(new EntregueState(entrega));
    }

    @Override
    public String getNome() {
        return "Em Rota";
    }
}