package v1_sem_strategy;

public class Main {
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println(" VERSAO 1 - SEM STRATEGY");
        System.out.println("=================================");

        Pedido p1 = new Pedido("Ana", "calabresa", "M", 2);
        Pedido p2 = new Pedido("Bruno", "frango", "G", 1);
        Pedido p3 = new Pedido("Carla", "portuguesa", "P", 3);

        p1.processar();
        p2.processar();
        p3.processar();

        System.out.println("\nProblemas desta versao:");
        System.out.println("- Muitos if/else dentro da classe Pedido.");
        System.out.println("- Para adicionar novo sabor, precisa alterar Pedido.");
        System.out.println("- Preco, preparo e tempo ficam misturados na mesma classe.");
    }
}
