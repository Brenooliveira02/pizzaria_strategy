package v2_com_strategy;

public class PizzaPortuguesa implements PizzaStrategy {

    public String getNome() {
        return "Portuguesa";
    }

    public String preparar() {
        return "Massa, molho, queijo, presunto, ovo e cebola.";
    }

    public double getPrecoBase() {
        return 42.00;
    }

    public int getTempoPreparo() {
        return 14;
    }
}
