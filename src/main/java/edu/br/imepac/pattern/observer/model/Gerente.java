package edu.br.imepac.pattern.observer.model;

import edu.br.imepac.pattern.observer.observer.Observer;

import java.math.BigDecimal;

public class Gerente implements Observer {
    private String nome;
    public Gerente() {};

    public Gerente(String nome) {
        this.nome = nome;
    }

    @Override
    public void update(Estoque estoque) {
        BigDecimal valor = estoque.getValor();
        BigDecimal limite = new BigDecimal("1000.00");
        if  (valor.compareTo(limite) > 0) {
            System.out.println("Gerente "+nome+" :notificação de produto em estoque com valor de: " +
                    estoque.getValor());
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


}
