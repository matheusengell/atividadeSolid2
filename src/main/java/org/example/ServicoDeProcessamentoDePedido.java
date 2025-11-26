package org.example;

public class ServicoDeProcessamentoDePedido {
    private final ValidadorEstoque validador;
    private final CalculadoraCusto calculadora;
    private final RepositorioPedido repositorio;
    private final NotificadorPedido notificador;

    // Construtor para Injeção de Dependência (DIP)
    public ServicoDeProcessamentoDePedido(
            ValidadorEstoque validador,
            CalculadoraCusto calculadora,
            RepositorioPedido repositorio,
            NotificadorPedido notificador) {

        this.validador = validador;
        this.calculadora = calculadora;
        this.repositorio = repositorio;
        this.notificador = notificador;

    }
    // A única responsabilidade deste método é garantir o FLUXO
    public Pedido processar(Pedido pedido) throws Exception {

        validador.validar(pedido);

        double valorFinal = calculadora.calcularValorFinal(pedido);
        pedido.setValorFinal(valorFinal);

        pedido.setPago(true);

        repositorio.salvar(pedido);

        notificador.enviarConfirmacao(pedido);

        return pedido;

    }
}