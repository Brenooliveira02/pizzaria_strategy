package v3_strategy_anotacoes;

@SaborPizza(nome = "portuguesa", precoBase = 42.00, tempoPreparo = 14)
public class PizzaPortuguesa implements PizzaStrategy {

    public String preparar() {
        return "Massa, molho, queijo, presunto, ovo e cebola.";
    }
}
