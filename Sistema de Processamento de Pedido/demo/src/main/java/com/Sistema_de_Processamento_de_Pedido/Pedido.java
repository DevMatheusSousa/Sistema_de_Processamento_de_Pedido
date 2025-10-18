package com.Sistema_de_Processamento_de_Pedido;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class Pedido {
    private Long id; // -> identificador único do pedido, vai ser pesistido no banco de dados
    private List<ItemPedido> itens; // -> lista de itens do pedido
    private StatusPedido status; // -> status do pedido
    private String emailCliente; // -> email do cliente

    public Pedido(Long id, String emailCliente){ // -> construtor do pedido
        this.id = id; // -> identificador único do pedido, vai ser pesistido no banco de dados
        this.emailCliente = emailCliente; // -> email do cliente
        this.status = StatusPedido.PENDENTE; // -> status do pedido que foi inicilizado como pendente por padrão
        this.itens = new ArrayList<>(); // -> lista de itens do pedido que foi inicilizada como uma lista vazia para evitar NullPointerException
    }

    /*
     * Vamos criar um método para adicionar um item ao pedido
     * vamos explicar como o metodo funciona:
     * - o metodo recebe um objeto ItemPedido como parametro
     * - o metodo adiciona o item a lista de itens do pedido
     * - o metodo retorna void, pois não retorna nada
     */

    public void adicionarItem(ItemPedido item){ 
        itens.add(item);
    }

    /*
     * Vamos criar um método para remover um item do pedido
     * vamos explicar como o metodo funciona:
     * - o metodo recebe um objeto ItemPedido como parametro
     * - o metodo remove o item da lista de itens do pedido
     * - o metodo retorna void, pois não retorna nada
     */

    public void removerItem(ItemPedido item){
        itens.remove(item);
    }

    /*
     * Vamos criar um método para calcular o total do pedido
     * vamos explicar como o metodo funciona:
     * - o metodo recebe um objeto ItemPedido como parametro
     * - o metodo calcula o total do pedido 
     * - o metodo retorna void, pois não retorna nada
     * Criamos Double total = 0.0; para armazenar o total do pedido
     * depois chamaos total = (double) itens.stream().mapToDouble(item -> item.getPreco() * item.getQuantidade()).sum(); para calcular o total do pedido
     * esse trecho depois do = chama intens stream e mapToDouble para calcular o total do pedido
     * e expressao lambda item -> item.getPreco() * item.getQuantidade() para calcular o total de cada item
     * e o sum() para somar todos os totais de cada item
     * depois imprimimos o total do pedido com System.out.println("Total do pedido: " + total);
     * e retornamos true para indicar que o calculo foi realizado com sucesso
     */

    public boolean calcularTotal(){
        Double total = 0.0;
        total = (double) itens.stream().mapToDouble(item -> item.getPreco() * item.getQuantidade()).sum();
        System.out.println("Total do pedido: " + total);
        return true;
    }

    public void setStatus(StatusPedido status){
        this.status = status;
    }

    public StatusPedido getStatus(){
        return status;
    }

    public String getEmailCliente(){
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente){
        this.emailCliente = emailCliente;
    }

    public List<ItemPedido> getItens(){
        return itens;
    }

    public Long getId(){
        return id;
    }

    

    @Override
    public String toString(){
        return "Pedido [id=" + id + ", itens=" + itens + ", status=" + status + ", emailCliente=" + emailCliente + "]";
        // esse trecho depois do = chama o toString dos objetos itens, status e emailCliente
    }

    //vamos criar equals e hashCode para comparar objetos Pedido
    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }
        if(obj == null || getClass() != obj.getClass()){
            return false;
        }
        Pedido pedido = (Pedido) obj; // -> cast do objeto obj para Pedido
        return Objects.equals(id, pedido.id) && Objects.equals(itens, pedido.itens) 
        && status == pedido.status && Objects.equals(emailCliente, pedido.emailCliente);
        // esse trecho depois do = chama o equals dos objetos id, itens, status e emailCliente
    }

    @Override
    public int hashCode(){
        return Objects.hash(id, itens, status, emailCliente);
    }
}
