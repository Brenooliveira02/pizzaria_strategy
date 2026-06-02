package v3_strategy_anotacoes;

@SaborPizza(nome = "frango", precoBase = 38.00, tempoPreparo = 12)
public class PizzaFrango implements PizzaStrategy {

    public String preparar() {
        return "Massa, molho, frango desfiado e catupiry.";
    }
}
