package v2_com_strategy;

public class PizzaCalabresa implements PizzaStrategy {

    public String getNome() {
        return "Calabresa";
    }

    public String preparar() {
        return "Massa, molho, queijo, calabresa e cebola.";
    }

    public double getPrecoBase() {
        return 35.00;
    }

    public int getTempoPreparo() {
        return 10;
    }
}
