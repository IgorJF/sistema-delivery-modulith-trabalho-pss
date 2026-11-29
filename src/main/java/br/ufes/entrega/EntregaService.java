package br.ufes.entrega;

import java.util.List;

public interface EntregaService {

    EntregaDTO criarEntrega(long pedidoId, String endereco);

    EntregaDTO despachar(long id);

    EntregaDTO concluir(long id);

    EntregaDTO buscarPorPedidoId(long pedidoId);

    List<EntregaDTO> listar();
}