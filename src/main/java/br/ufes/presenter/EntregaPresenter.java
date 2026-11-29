package br.ufes.presenter;

import br.ufes.entrega.EntregaDTO;
import br.ufes.entrega.EntregaService;
import br.ufes.view.EntregaView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.format.DateTimeFormatter;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class EntregaPresenter {
    private final EntregaView view;
    private final EntregaService entregaService;
    
    public EntregaPresenter(EntregaService entregaService){
        this.entregaService = entregaService;
        this.view = new EntregaView();
        configuraView();
    }
    
    private void configuraView(){
        view.setVisible(false);
        atualizarTabela();
        
        view.getBtnDespachar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                    despachar();
                } catch (Exception ex){
                    JOptionPane.showMessageDialog(view, "Falha: " + ex.getMessage());
                }
            }
        });
        
        view.getBtnConcluir().addActionListener(new ActionListener() {
           @Override
           public void actionPerformed(ActionEvent e){
                try{
                    concluir();
                } catch (Exception ex){
                    JOptionPane.showMessageDialog(view, "Falha: " + ex.getMessage());
                }
            }  
        });
        
        view.getBtnFechar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e){
                try{
                    fechar();
                } catch (Exception ex){
                    JOptionPane.showMessageDialog(view, "Falha: " + ex.getMessage());
                }
            }
        });
        
        view.setVisible(true);
    }
            
    private void despachar(){
        int linha = view.getTblEntregas().getSelectedRow();
        if(linha == -1){
            throw new RuntimeException("Selecione uma entrega na tabela");
        }
        
        long id = Long.parseLong(view.getTblEntregas().getValueAt(linha, 0).toString());
        entregaService.despachar(id);
        JOptionPane.showMessageDialog(view, "Entrega despachada com sucesso!");
        atualizarTabela();
    }
    
    private void concluir(){
        int linha = view.getTblEntregas().getSelectedRow();
        if(linha == -1){
            throw new RuntimeException("Selecione uma entrega na tabela");
        }
        
        long id = Long.parseLong(view.getTblEntregas().getValueAt(linha, 0).toString());
        entregaService.concluir(id);
        JOptionPane.showMessageDialog(view, "Entrega despachada com sucesso!");
        atualizarTabela();
    }
    
    public void atualizarTabela(){
        DefaultTableModel model = (DefaultTableModel) view.getTblEntregas().getModel();
        model.setRowCount(0);
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        
        for(EntregaDTO entrega : entregaService.listar()){
            String dataSaida = "-";
            if(entrega.getDataSaida() != null){
                dataSaida = entrega.getDataSaida().format(formatter);
            }
            
            String dataEntrega = "-";
            if(entrega.getDataEntrega() != null){
                dataEntrega = entrega.getDataEntrega().format(formatter);
            }
            
            model.addRow(new Object[]{
                entrega.getId(),
                entrega.getPedidoId(),
                entrega.getEndereco(),
                entrega.getStatus(),
                dataSaida,
                dataEntrega
            });
        }
    }
    
    private void fechar(){
        view.dispose();
    }
    
    public EntregaView getView(){
        return view;
    }
}
