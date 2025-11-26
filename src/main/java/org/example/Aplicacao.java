package org.example;

public class Aplicacao {
    public static void main(String[] args) {

        ValidadorEstoque validador = new ValidadorEstoque();
        CalculadoraCusto calculadora = new CalculadoraCusto();
        RepositorioPedido repositorio = new RepositorioPedido();
        NotificadorPedido notificador = new NotificadorPedido();

        ServicoDeProcessamentoDePedido servico = new ServicoDeProcessamentoDePedido(
                validador, calculadora, repositorio, notificador
        );
        Pedido pedido1 = new Pedido("Pedido 1", 400.00, 2, "matheusengel@gmail.com");

        System.out.println("--- INICIANDO PROCESSAMENTO DO PEDIDO ---");


        try {
            Pedido pedidoProcessado = servico.processar(pedido1);

            System.out.println("\n--- RESULTADO FINAL ---");
            System.out.println("Status do Pedido " + pedidoProcessado.getId() + ": PAGO");
            System.out.println("Valor Bruto: R$" + pedidoProcessado.getValorBruto());
            System.out.println("Valor Final (com taxas): R$" + pedidoProcessado.getValorFinal());

        } catch (Exception e) {
            System.out.println("Falha no processamento: " + e.getMessage());
        }
    }
}
