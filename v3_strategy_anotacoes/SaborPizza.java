package v3_strategy_anotacoes;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface SaborPizza {
    String nome();
    double precoBase();
    int tempoPreparo();
    boolean vegetariana() default false;
}
