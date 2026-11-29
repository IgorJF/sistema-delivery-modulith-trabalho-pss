package br.ufes.entrega;

import java.time.LocalDateTime;

public class EntregaDTO {

    private final long id;
    private final long pedidoId;
    private final String endereco;
    private final String status;
    private final LocalDateTime dataSaida;
    private final LocalDateTime dataEntrega;

    public EntregaDTO(long id, long pedidoId, String endereco, String status, LocalDateTime dataSaida, LocalDateTime dataEntrega) {
        this.id = id;
        this.pedidoId = pedidoId;
        this.endereco = endereco;
        this.status = status;
        this.dataSaida = dataSaida;
        this.dataEntrega = dataEntrega;
    }

    public long getId() {
        return id;
    }

    public long getPedidoId() {
        return pedidoId;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getDataSaida() {
        return dataSaida;
    }

    public LocalDateTime getDataEntrega() {
        return dataEntrega;
    }

    @Override
    public String toString() {
        return "Entrega #" + id + " - Pedido #" + pedidoId + " (" + status + ")";
    }
}