package br.ufes.presenter;

import br.ufes.entrega.EntregaDTO;
import br.ufes.entrega.EntregaService;
import br.ufes.view.EntregaView;
import java.time.format.DateTimeFormatter;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ana-luiza
 */
public class EntregaPresenter {
    private final EntregaView view;
    private final EntregaService entregaService;
    
    public EntregaPresenter(EntregaService entregaService){
        this.entregaService = entregaService;
        this.view = new EntregaView();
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
    
    public EntregaView getView(){
        return view;
    }
}
