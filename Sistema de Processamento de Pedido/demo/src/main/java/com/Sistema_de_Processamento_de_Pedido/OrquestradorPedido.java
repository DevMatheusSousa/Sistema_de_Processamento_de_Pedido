package com.Sistema_de_Processamento_de_Pedido;

public class OrquestradorPedido {
    private PersistenciaPedido persistencia;
    private ServicoNotificacao notificacao;
    private ValidadorPedido validador;

    public OrquestradorPedido(PersistenciaPedido persistencia, ServicoNotificacao notificacao, ValidadorPedido validador){
        this.persistencia = persistencia;
        this.notificacao = notificacao;
        this.validador = validador;
    }

    public void processarPedido(Pedido pedido){
        if(validador.validarPedido(pedido)){
            persistencia.salvar(pedido);
            notificacao.notificarCliente(pedido);
            pedido.setStatus(StatusPedido.PROCESSANDO);
            persistencia.atualizarPedido(pedido);
            notificacao.enviarAtualizacaoStatus(pedido);
            System.out.println("Pedido " + pedido.getId() + " processado com sucesso" + pedido.getId());
        }else{
            System.out.println("Pedido " + pedido.getId() + " não processado" + pedido.getId());
        }
    }   
    public void atualizarStatusPedido(Pedido pedido){
        if(validador.validarPedido(pedido)){
            persistencia.atualizarPedido(pedido);
            notificacao.enviarAtualizacaoStatus(pedido);
        }
    }

    public void enviarConfirmacaoPedido(Pedido pedido){
        if(validador.validarPedido(pedido)){
            persistencia.enviarConfirmacaoPedido(pedido);
            notificacao.enviarConfirmacaoPedido(pedido);
        }
    }

    public void deletarPedido(Pedido pedido){
        if(validador.validarPedido(pedido)){
            persistencia.deletarPedido(pedido);
            notificacao.enviarConfirmacaoPedido(pedido);
        }
    }
    public void buscarPedidoPorId(Pedido pedido){
        if(validador.validarPedido(pedido)){
            persistencia.buscarPedidoPorId(pedido);
            notificacao.notificarCliente(pedido);
        }
    }


    
    


}
