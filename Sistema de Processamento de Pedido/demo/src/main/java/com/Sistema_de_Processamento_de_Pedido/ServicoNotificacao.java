package com.Sistema_de_Processamento_de_Pedido;

public class ServicoNotificacao {
    public void notificarCliente(Pedido pedido){
        System.out.println("Notificando cliente: " + pedido.getEmailCliente() + " para o pedido: " + pedido.getId()
        + " com status: " + pedido.getStatus());
        System.out.println("Cliente " + pedido.getEmailCliente() + " notificado com sucesso");
    }

    public void enviarAtualizacaoStatus(Pedido pedido){
        System.out.println("Enviando atualização de status para o cliente: " + pedido.getEmailCliente() + " para o pedido: " + pedido.getId()
        + " com status: " + pedido.getStatus());
        System.out.println("Cliente " + pedido.getEmailCliente() + " atualizado com sucesso");
    }

    public void enviarConfirmacaoPedido(Pedido pedido){
        System.out.println("Enviando confirmação de pedido para o cliente: " + pedido.getEmailCliente() + " para o pedido: " + pedido.getId()
        + " com status: " + pedido.getStatus());
        System.out.println("Cliente " + pedido.getEmailCliente() + " confirmado com sucesso");
    }
    
}
