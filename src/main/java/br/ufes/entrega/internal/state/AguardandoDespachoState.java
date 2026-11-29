package br.ufes.entrega.internal.state;

import br.ufes.entrega.internal.model.Entrega;
import java.time.LocalDateTime;

public class AguardandoDespachoState extends EntregaState {

    public AguardandoDespachoState(Entrega entrega) {
        super(entrega);
    }

    @Override
    public void despachar() {
        entrega.setDataSaida(LocalDateTime.now());
        entrega.setEstado(new EmRotaState(entrega));
    }

    @Override
    public String getNome() {
        return "Aguardando Despacho";
    }
}