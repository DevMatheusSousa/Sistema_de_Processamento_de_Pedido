package com.Sistema_de_Processamento_de_Pedido;

public class ValidadorPedido {
    public boolean validarPedido(Pedido pedido) {
        if (pedido.getItens().isEmpty()) {
            System.out.println("Erro de validação: Pedido sem itens" + pedido.toString());
            return false;
        }
        if (pedido.getEmailCliente() == null || pedido.getEmailCliente().isEmpty()) {
            System.out.println("Erro de validação: Pedido sem email" + pedido.toString());
            return false;
        }
        System.out.println("Pedido " + pedido.getId() + " validado com sucesso" + "Cliente: " + pedido.getEmailCliente());
        return true;
    }
}
