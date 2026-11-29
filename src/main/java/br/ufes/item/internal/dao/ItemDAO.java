package br.ufes.item.internal.dao;

import br.ufes.item.internal.model.Item;
import java.util.List;
import java.util.Optional;

public interface ItemDAO {
    void inserir(Item item);
    Optional<Item> buscarPorId(long id);
    List<Item> listar();
    void atualizar(Item item);
    void deletar(long id);
}
