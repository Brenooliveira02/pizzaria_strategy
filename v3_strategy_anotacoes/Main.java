package v3_strategy_anotacoes;

public class Main {
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println(" VERSAO 3 - STRATEGY + ANOTACOES");
        System.out.println("=================================");

        Cardapio cardapio = new Cardapio();

        cardapio.registrar(PizzaCalabresa.class);
        cardapio.registrar(PizzaFrango.class);
        cardapio.registrar(PizzaPortuguesa.class);
        cardapio.registrar(PizzaMarguerita.class);

        cardapio.exibirCardapio();

        Pedido p1 = new Pedido("Ana", "M", 2, cardapio.buscar("calabresa"));
        Pedido p2 = new Pedido("Bruno", "G", 1, cardapio.buscar("frango"));
        Pedido p3 = new Pedido("Carla", "P", 3, cardapio.buscar("portuguesa"));

        p1.processar();
        p2.processar();
        p3.processar();

        System.out.println("\nMelhoria:");
        System.out.println("- As informacoes do sabor ficam na anotacao @SaborPizza.");
        System.out.println("- O Cardapio usa reflexao para ler as anotacoes.");
        System.out.println("- Pedido continua sem conhecer classes concretas de pizza.");
    }
}
