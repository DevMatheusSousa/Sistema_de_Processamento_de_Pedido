package com.Sistema_de_Processamento_de_Pedido;

public class AplicacaoEcommerce {
    
    public static void main(String[] args){
        Pedido pedido = new Pedido(1L, "joao@gmail.com");
        pedido.adicionarItem(new ItemPedido(1L, "Camiseta", 1, 100.0));
        pedido.adicionarItem(new ItemPedido(2L, "Calça", 1, 200.0));
        pedido.calcularTotal();
        System.out.println(pedido.toString());
        OrquestradorPedido orquestrador = new OrquestradorPedido(new PersistenciaPedido(), new ServicoNotificacao(), new ValidadorPedido());
        orquestrador.processarPedido(pedido);
        orquestrador.atualizarStatusPedido(pedido);
        orquestrador.enviarConfirmacaoPedido(pedido);
        orquestrador.deletarPedido(pedido);
        orquestrador.buscarPedidoPorId(pedido);
        System.out.println(pedido.toString());
        System.out.println("Pedido processado com sucesso");

        //Criando um novo pedido
        Pedido pedido2 = new Pedido(2L, "maria@gmail.com");
        pedido2.adicionarItem(new ItemPedido(3L, "Camiseta", 1, 100.0));
        pedido2.adicionarItem(new ItemPedido(4L, "Calça", 1, 200.0));
        pedido2.calcularTotal();
        System.out.println(pedido2.toString());
        orquestrador.processarPedido(pedido2);
        orquestrador.atualizarStatusPedido(pedido2);
        orquestrador.enviarConfirmacaoPedido(pedido2);
        orquestrador.deletarPedido(pedido2);

        //Deletando o pedido
        orquestrador.deletarPedido(pedido);
        orquestrador.deletarPedido(pedido2);
        System.out.println("Pedidos deletados com sucesso");


    }
}
