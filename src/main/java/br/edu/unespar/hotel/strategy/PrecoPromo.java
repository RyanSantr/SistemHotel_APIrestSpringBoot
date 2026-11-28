package br.edu.unespar.hotel.strategy;

import br.edu.unespar.hotel.model.Quarto;

public class PrecoPromo implements Preco {


    @Override
    public double calcular(Quarto quarto, int dias) {
        return  quarto.getValorDiaria() * 0.79;
    }
}
