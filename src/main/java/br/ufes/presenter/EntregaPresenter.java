package br.ufes.presenter;

import br.ufes.entrega.EntregaService;
import br.ufes.view.EntregaView;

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
    
    public EntregaView getView(){
        return view;
    }
}
