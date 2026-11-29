package br.ufes.entrega.internal.service;

import br.ufes.entrega.EntregaDTO;
import br.ufes.entrega.EntregaService;
import br.ufes.entrega.internal.dao.EntregaDAOImpl;
import br.ufes.entrega.internal.dao.IEntregaDAO;
import br.ufes.entrega.internal.model.Entrega;
import br.ufes.pagamento.IPagamentoObserver;
import br.ufes.pagamento.IPagamentoService;
import br.ufes.pagamento.PagamentoAprovadoEvento;
import br.ufes.pagamento.PagamentoRecusadoEvento;
import br.ufes.pedido.PedidoDTO;
import br.ufes.pedido.PedidoService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class EntregaServiceImpl implements EntregaService, IPagamentoObserver {

    private final IEntregaDAO entregaDAO;
    private final PedidoService pedidoService;

    public EntregaServiceImpl(IPagamentoService pagamentoService, PedidoService pedidoService) {
        this.entregaDAO = new EntregaDAOImpl();
        this.pedidoService = pedidoService;
        pagamentoService.adicionarObservador(this);
    }

    @Override
    public EntregaDTO criarEntrega(long pedidoId, String endereco) {
        if (endereco == null || endereco.trim().isEmpty()) {
            throw new IllegalArgumentException("O endereço de entrega é obrigatório.");
        }
        if (entregaDAO.buscarPorPedidoId(pedidoId).isPresent()) {
            throw new IllegalStateException("Já existe uma entrega cadastrada para este pedido.");
        }

        Entrega entrega = new Entrega(pedidoId, endereco.trim());
        entregaDAO.inserir(entrega);
        return converterParaDTO(entrega);
    }

    @Override
    public EntregaDTO despachar(long id) {
        Entrega entrega = buscarEntidadePorId(id);
        entrega.despachar();
        entregaDAO.atualizar(entrega);
        return converterParaDTO(entrega);
    }

    @Override
    public EntregaDTO concluir(long id) {
        Entrega entrega = buscarEntidadePorId(id);
        entrega.concluir();
        entregaDAO.atualizar(entrega);
        return converterParaDTO(entrega);
    }

    @Override
    public EntregaDTO buscarPorPedidoId(long pedidoId) {
        Entrega entrega = entregaDAO.buscarPorPedidoId(pedidoId)
                .orElseThrow(() -> new RuntimeException("Entrega não encontrada para o pedido: " + pedidoId));
        return converterParaDTO(entrega);
    }
    
    @Override
    public void notificarAprovacao(PagamentoAprovadoEvento eventoAprovado){
        Optional<PedidoDTO> pedido = pedidoService.buscarPorId(eventoAprovado.getPedidoId());
        if(pedido.isEmpty()){
            throw new RuntimeException("Pedido não encontrado com ID: " + eventoAprovado.getPedidoId());
        }
        criarEntrega(pedido.get().getId(), pedido.get().getEnderecoCliente());
    }
    
    @Override
    public void notificarRecusa(PagamentoRecusadoEvento eventoRecusado){}
    
    @Override
    public List<EntregaDTO> listar() {
        List<EntregaDTO> listaDTO = new ArrayList<>();
        for (Entrega entrega : entregaDAO.listar()) {
            listaDTO.add(converterParaDTO(entrega));
        }
        return listaDTO;
    }

    private Entrega buscarEntidadePorId(long id) {
        return entregaDAO.buscarPorId(id)
                .orElseThrow(() -> new RuntimeException("Entrega não encontrada com ID: " + id));
    }

    private EntregaDTO converterParaDTO(Entrega entrega) {
        return new EntregaDTO(
                entrega.getId(),
                entrega.getPedidoId(),
                entrega.getEndereco(),
                entrega.getEstado().getNome(),
                entrega.getDataSaida(),
                entrega.getDataEntrega()
        );
    }
}