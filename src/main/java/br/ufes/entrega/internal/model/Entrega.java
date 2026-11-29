package br.ufes.entrega.internal.model;

import br.ufes.entrega.internal.state.AguardandoDespachoState;
import br.ufes.entrega.internal.state.EntregaState;
import java.time.LocalDateTime;

public class Entrega {

    private long id;
    private long pedidoId;
    private String endereco;
    private LocalDateTime dataSaida;
    private LocalDateTime dataEntrega;
    private EntregaState estado;

    public Entrega(long pedidoId, String endereco) {
        this.pedidoId = pedidoId;
        this.endereco = endereco;
        this.estado = new AguardandoDespachoState(this);
    }

    public void despachar() {
        this.estado.despachar();
    }

    public void concluir() {
        this.estado.concluir();
    }

    public void setEstado(EntregaState estado) {
        this.estado = estado;
    }

    public EntregaState getEstado() {
        return estado;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getPedidoId() {
        return pedidoId;
    }

    public String getEndereco() {
        return endereco;
    }

    public LocalDateTime getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(LocalDateTime dataSaida) {
        this.dataSaida = dataSaida;
    }

    public LocalDateTime getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDateTime dataEntrega) {
        this.dataEntrega = dataEntrega;
    }
}