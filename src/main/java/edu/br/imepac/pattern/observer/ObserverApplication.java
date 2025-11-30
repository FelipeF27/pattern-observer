package edu.br.imepac.pattern.observer;

import edu.br.imepac.pattern.observer.model.Estoque;
import edu.br.imepac.pattern.observer.model.Gerente;
import org.springframework.boot.SpringApplication;

import java.math.BigDecimal;

@SpringBootApplication
public class ObserverApplication {
    public static void main(String[] args) {
        SpringApplication.run(ObserverApplication.class, args);

        BigDecimal valorinicial = new BigDecimal("1100.00");
        BigDecimal desconto = new BigDecimal("10.00");
        Gerente gerente = new Gerente("João");
        Estoque estoque = new Estoque("Camiseta", valorinicial, desconto);
        estoque.attach(gerente);
        estoque.setValor(valorinicial);
    }
}
