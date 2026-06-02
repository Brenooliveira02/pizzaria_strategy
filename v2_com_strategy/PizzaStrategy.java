package v2_com_strategy;

public interface PizzaStrategy {
    String getNome();
    String preparar();
    double getPrecoBase();
    int getTempoPreparo();
}
