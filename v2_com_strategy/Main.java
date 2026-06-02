package v2_com_strategy;

public class Main {
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println(" VERSAO 2 - COM STRATEGY");
        System.out.println("=================================");

        Pedido p1 = new Pedido("Ana", "M", 2, new PizzaCalabresa());
        Pedido p2 = new Pedido("Bruno", "G", 1, new PizzaFrango());
        Pedido p3 = new Pedido("Carla", "P", 3, new PizzaPortuguesa());

        p1.processar();
        p2.processar();
        p3.processar();

        System.out.println("\nAna mudou de ideia antes de confirmar o pedido...");
        p1.trocarPizza(new PizzaFrango());
        p1.processar();

        System.out.println("\nMelhoria:");
        System.out.println("- Cada sabor possui sua propria classe.");
        System.out.println("- Pedido depende apenas da interface PizzaStrategy.");
        System.out.println("- Para criar novo sabor, basta criar uma nova estrategia.");
    }
}
