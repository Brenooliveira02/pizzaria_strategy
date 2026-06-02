package v3_strategy_anotacoes;

@SaborPizza(nome = "calabresa", precoBase = 35.00, tempoPreparo = 10)
public class PizzaCalabresa implements PizzaStrategy {

    public String preparar() {
        return "Massa, molho, queijo, calabresa e cebola.";
    }
}
