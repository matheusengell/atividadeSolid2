package org.example;

public class RepositorioPedido {
    public void salvar(Pedido pedido) {
       System.out.println("-> Persistência: Pedido " + pedido.getId() + " salvo no banco de dados.");
    }
}
