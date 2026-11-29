package br.ufes.entrega.internal.dao;

import br.ufes.entrega.internal.model.Entrega;
import java.util.List;
import java.util.Optional;

public interface IEntregaDAO {

    void inserir(Entrega entrega);

    Optional<Entrega> buscarPorId(long id);

    Optional<Entrega> buscarPorPedidoId(long pedidoId);

    List<Entrega> listar();

    void atualizar(Entrega entrega);
}