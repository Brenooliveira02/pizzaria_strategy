package v3_strategy_anotacoes;

@SaborPizza(nome = "marguerita", precoBase = 36.00, tempoPreparo = 9, vegetariana = true)
public class PizzaMarguerita implements PizzaStrategy {

    public String preparar() {
        return "Massa, molho de tomate, mussarela, tomate e manjericao.";
    }
}
