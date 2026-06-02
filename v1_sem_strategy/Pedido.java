package v1_sem_strategy;

public class Pedido {

    private String cliente;
    private String sabor;
    private String tamanho;
    private int quantidade;

    public Pedido(String cliente, String sabor, String tamanho, int quantidade) {
        this.cliente = cliente;
        this.sabor = sabor;
        this.tamanho = tamanho;
        this.quantidade = quantidade;
    }

    public void processar() {
        System.out.println("\nPedido de " + cliente);
        System.out.println("Sabor: " + sabor);
        System.out.println("Tamanho: " + tamanho);
        System.out.println("Quantidade: " + quantidade);

        prepararPizza();

        double total = calcularPreco() * quantidade;
        System.out.printf("Total: R$ %.2f%n", total);
    }

    private void prepararPizza() {
        if (sabor.equalsIgnoreCase("calabresa")) {
            System.out.println("Preparo: massa, molho, queijo, calabresa e cebola.");
            System.out.println("Tempo estimado: 10 minutos.");
        } else if (sabor.equalsIgnoreCase("frango")) {
            System.out.println("Preparo: massa, molho, frango desfiado e catupiry.");
            System.out.println("Tempo estimado: 12 minutos.");
        } else if (sabor.equalsIgnoreCase("portuguesa")) {
            System.out.println("Preparo: massa, molho, queijo, presunto, ovo e cebola.");
            System.out.println("Tempo estimado: 14 minutos.");
        } else {
            System.out.println("Sabor nao encontrado.");
        }
    }

    private double calcularPreco() {
        double precoBase;

        if (sabor.equalsIgnoreCase("calabresa")) {
            precoBase = 35.00;
        } else if (sabor.equalsIgnoreCase("frango")) {
            precoBase = 38.00;
        } else if (sabor.equalsIgnoreCase("portuguesa")) {
            precoBase = 42.00;
        } else {
            precoBase = 0;
        }

        if (tamanho.equalsIgnoreCase("M")) {
            precoBase *= 1.3;
        } else if (tamanho.equalsIgnoreCase("G")) {
            precoBase *= 1.6;
        }

        return precoBase;
    }
}
