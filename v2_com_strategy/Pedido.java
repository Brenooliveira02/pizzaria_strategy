package v2_com_strategy;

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

    public void trocarPizza(PizzaStrategy novaPizza) {
        this.pizza = novaPizza;
    }

    public void processar() {
        System.out.println("\nPedido de " + cliente);
        System.out.println("Pizza: " + pizza.getNome());
        System.out.println("Tamanho: " + tamanho);
        System.out.println("Quantidade: " + quantidade);
        System.out.println("Preparo: " + pizza.preparar());
        System.out.println("Tempo estimado: " + pizza.getTempoPreparo() + " minutos");
        System.out.printf("Total: R$ %.2f%n", calcularTotal());
    }

    private double calcularTotal() {
        double preco = pizza.getPrecoBase();

        if (tamanho.equalsIgnoreCase("M")) {
            preco *= 1.3;
        } else if (tamanho.equalsIgnoreCase("G")) {
            preco *= 1.6;
        }

        return preco * quantidade;
    }
}
