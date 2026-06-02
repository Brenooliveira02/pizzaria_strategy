package v3_strategy_anotacoes;

import java.util.LinkedHashMap;
import java.util.Map;

public class Cardapio {

    private Map<String, PizzaStrategy> pizzas = new LinkedHashMap<>();

    public void registrar(Class<? extends PizzaStrategy> classe) {
        if (!classe.isAnnotationPresent(SaborPizza.class)) {
            System.out.println("Classe ignorada: " + classe.getSimpleName());
            return;
        }

        try {
            SaborPizza dados = classe.getAnnotation(SaborPizza.class);
            PizzaStrategy pizza = classe.getDeclaredConstructor().newInstance();
            pizzas.put(dados.nome(), pizza);
        } catch (Exception e) {
            System.out.println("Erro ao registrar pizza: " + classe.getSimpleName());
        }
    }

    public PizzaStrategy buscar(String nome) {
        PizzaStrategy pizza = pizzas.get(nome.toLowerCase());

        if (pizza == null) {
            throw new IllegalArgumentException("Sabor nao encontrado: " + nome);
        }

        return pizza;
    }

    public void exibirCardapio() {
        System.out.println("\nCardapio:");

        for (PizzaStrategy pizza : pizzas.values()) {
            SaborPizza dados = pizza.getClass().getAnnotation(SaborPizza.class);
            System.out.printf("- %s | R$ %.2f | %d min%s%n",
                    dados.nome(),
                    dados.precoBase(),
                    dados.tempoPreparo(),
                    dados.vegetariana() ? " | vegetariana" : "");
        }
    }
}
