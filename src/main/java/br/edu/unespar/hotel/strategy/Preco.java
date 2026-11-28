package br.edu.unespar.hotel.strategy;

import br.edu.unespar.hotel.model.Quarto;

public interface Preco {

    double calcular(Quarto quarto, int dias);
}
