package org.example;

public class NotificadorPedido {
    public void enviarConfirmacao(Pedido pedido) {
        if (pedido.isPago()) {
            System.out.println("-> Notificação: Email de confirmação enviado para: " + pedido.getEmailCliente());
        }
    }
}
