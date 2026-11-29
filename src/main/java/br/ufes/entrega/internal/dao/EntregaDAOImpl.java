package br.ufes.entrega.internal.dao;

import br.ufes.entrega.internal.model.Entrega;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class EntregaDAOImpl implements IEntregaDAO {
    private final List<Entrega> entregas;
    private long proximoId;

    public EntregaDAOImpl() {
        this.entregas = new ArrayList<>();
        this.proximoId = 1;
    }

    @Override
    public void inserir(Entrega entrega) {
        entrega.setId(proximoId++);
        entregas.add(entrega);
    }

    @Override
    public Optional<Entrega> buscarPorId(long id) {
        for (Entrega entrega : entregas) {
            if (entrega.getId() == id) {
                return Optional.of(entrega);
            }
        }
        return Optional.empty();
    }

    @Override
    public Optional<Entrega> buscarPorPedidoId(long pedidoId) {
        for (Entrega entrega : entregas) {
            if (entrega.getPedidoId() == pedidoId) {
                return Optional.of(entrega);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Entrega> listar() {
        return new ArrayList<>(entregas);
    }

    @Override
    public void atualizar(Entrega entrega) {
        for (int i = 0; i < entregas.size(); i++) {
            if (entregas.get(i).getId() == entrega.getId()) {
                entregas.set(i, entrega);
                return;
            }
        }
    }
}