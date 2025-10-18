package com.Sistema_de_Processamento_de_Pedido;

public class PersistenciaPedido {
    
    public void salvar(Pedido pedido){
        if(pedido == null){
            System.out.println("Pedido não encontrado");
            return;
        }
        System.out.println("Pedido " + pedido.getId() + " salvo com sucesso");
    }

    public void buscarPedidoPorId(Pedido pedido){
        if(pedido == null){
            System.out.println("Pedido não encontrado");
            return;
        }
       System.out.println("Pedido " + pedido.getId() + " encontrado com sucesso");

    }

    public void atualizarPedido(Pedido pedido){
        if(pedido == null){
            System.out.println("Pedido não encontrado");
            return;
        }
        System.out.println("Pedido " + pedido.getId() + " atualizado com sucesso");
    }

    public void deletarPedido(Pedido pedido){
        if(pedido == null){
            System.out.println("Pedido não encontrado");
            return;
        }
        System.out.println("Pedido " + pedido.getId() + " deletado com sucesso");
    }

    public void enviarConfirmacaoPedido(Pedido pedido){
        if(pedido == null){
            System.out.println("Pedido não encontrado");
            return;
        }
        System.out.println("Pedido " + pedido.getId() + " confirmado com sucesso");
    }
}
