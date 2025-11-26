package org.example;

public class ValidadorEstoque {

    public void validar(Pedido pedido) throws Exception {
        if (pedido.getQuantidadeItens() > 100){
            throw new Exception("Inválido chefe!");
        }
        System.out.println("Validação deu boa");
    }
}
