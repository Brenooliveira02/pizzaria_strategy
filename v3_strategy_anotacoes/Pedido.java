package v3_strategy_anotacoes;

public class Pedido {

    private String cliente;
    private String tamanho;
    private int quantidade;
    private PizzaStrategy pizza;

    public Pedido(String cliente, String tamanho, int quantidade, PizzaStrategy pizza) {
        this.cliente = cliente;
        this.tamanho = tamanho;
        this.quantidade = quantidade;
        this.pizza = pizza;
    }

    public void processar() {
        SaborPizza dados = pizza.getClass().getAnnotation(SaborPizza.class);

        System.out.println("\nPedido de " + cliente);
        System.out.println("Pizza: " + dados.nome());
        System.out.println("Tamanho: " + tamanho);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Preparo: " + pizza.preparar());
        System.out.println("Tempo estimado: " + dados.tempoPreparo() + " minutos");
        System.out.printf("Total: R$ %.2f%n", calcularTotal(dados.precoBase()));
    }

    private double calcularTotal(double precoBase) {
        double preco = precoBase;

        if (tamanho.equalsIgnoreCase("M")) {
            preco *= 1.3;
        } else if (tamanho.equalsIgnoreCase("G")) {
            preco *= 1.6;
        }

        return preco * quantidade;
    }
}
