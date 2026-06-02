package v2_com_strategy;

public class PizzaFrango implements PizzaStrategy {

    public String getNome() {
        return "Frango com Catupiry";
    }

    public String preparar() {
        return "Massa, molho, frango desfiado e catupiry.";
    }

    public double getPrecoBase() {
        return 38.00;
    }

    public int getTempoPreparo() {
        return 12;
    }
}
